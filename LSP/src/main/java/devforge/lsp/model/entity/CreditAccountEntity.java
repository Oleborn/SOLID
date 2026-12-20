package devforge.lsp.model.entity;

import devforge.lsp.exception.InsufficientFundsException;
import devforge.lsp.model.contract.WithdrawableAccount;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Кредитный счёт. Допускает отрицательный баланс в пределах кредитного лимита.
 *
 * <p>Реализует {@link WithdrawableAccount} самостоятельно, но <b>не</b>
 * наследует {@link BankAccountEntity}, поскольку нарушает его инвариант
 * неотрицательного баланса.</p>
 */
@Entity
@DiscriminatorValue("CREDIT")
@Getter
@NoArgsConstructor
public class CreditAccountEntity extends AbstractAccountEntity implements WithdrawableAccount {

    @Column(name = "credit_limit", precision = 19, scale = 2)
    private BigDecimal creditLimit;

    public CreditAccountEntity(String owner, BigDecimal initialBalance, BigDecimal creditLimit) {

        super(owner, initialBalance);

        if (creditLimit == null || creditLimit.signum() < 0) {
            throw new IllegalArgumentException("Кредитный лимит не может быть отрицательным");
        }

        this.creditLimit = creditLimit;
    }

    @Override
    public BigDecimal getAvailable() {
        return getBalance().add(creditLimit);
    }

    @Override
    public void withdraw(BigDecimal amount) {

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Сумма снятия должна быть положительной");
        }

        if (getAvailable().compareTo(amount) < 0) {
            throw new InsufficientFundsException(
                    "Превышен кредитный лимит: баланс=" + getBalance()
                    + ", сумма=" + amount + ", лимит=" + creditLimit);
        }

        debit(amount);
    }

    @Override
    public String accountType() {
        return "CREDIT";
    }
}