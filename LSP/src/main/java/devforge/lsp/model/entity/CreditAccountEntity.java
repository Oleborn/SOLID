package devforge.lsp.model.entity;

import devforge.lsp.exception.InsufficientFundsException;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Кредитный счёт. Допускает отрицательный баланс в пределах кредитного лимита.
 *
 * <p><b>Проблема (демонстрируется в блоке 5):</b> наследуется от
 * {@link BankAccountEntity}, чей инвариант — неотрицательный баланс.
 * Кредитный счёт этот инвариант нарушает, поэтому не может корректно
 * выступать подтипом {@code BankAccountEntity}.</p>
 *
 * <p>Обратите внимание: поле {@code balance} объявлено {@code protected}
 * в {@link AbstractAccountEntity}, поэтому наследник меняет его напрямую,
 * в обход любых проверок базового типа.</p>
 */
@Entity
@DiscriminatorValue("CREDIT")
@Getter
@NoArgsConstructor
public class CreditAccountEntity extends BankAccountEntity {

    @Column(name = "credit_limit", precision = 19, scale = 2)
    private BigDecimal creditLimit;

    public CreditAccountEntity(String owner, BigDecimal initialBalance, BigDecimal creditLimit) {

        super(owner, initialBalance);

        if (creditLimit == null || creditLimit.signum() < 0) {
            throw new IllegalArgumentException("Кредитный лимит не может быть отрицательным");
        }

        this.creditLimit = creditLimit;
    }

    /**
     * ПРОБЛЕМНОЕ переопределение: допускает отрицательный баланс
     * в пределах кредитного лимита.
     */
    @Override
    public void withdraw(BigDecimal amount) {

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Сумма снятия должна быть положительной");
        }

        BigDecimal newBalance = this.balance.subtract(amount);

        if (newBalance.compareTo(creditLimit.negate()) < 0) {
            throw new InsufficientFundsException(
                    "Превышен кредитный лимит: баланс=" + balance
                            + ", сумма=" + amount + ", лимит=" + creditLimit);
        }

        this.balance = newBalance;
    }

    @Override
    public String accountType() {
        return "CREDIT";
    }
}