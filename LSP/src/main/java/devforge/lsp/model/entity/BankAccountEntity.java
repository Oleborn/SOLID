package devforge.lsp.model.entity;

import devforge.lsp.exception.InsufficientFundsException;
import devforge.lsp.model.contract.WithdrawableAccount;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Обычный банковский счёт с инвариантом неотрицательного баланса.
 * Реализует возможность снятия средств.
 */
@Entity
@DiscriminatorValue("BANK")
@NoArgsConstructor
public class BankAccountEntity extends AbstractAccountEntity implements WithdrawableAccount {

    public BankAccountEntity(String owner, BigDecimal initialBalance) {
        super(owner, initialBalance);
    }

    @Override
    public BigDecimal getAvailable() {
        return getBalance();
    }

    @Override
    public void withdraw(BigDecimal amount) {

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Сумма снятия должна быть положительной");
        }

        if (getAvailable().compareTo(amount) < 0) {
            throw new InsufficientFundsException(
                    "Недостаточно средств: баланс=" + getBalance() + ", запрошено=" + amount);
        }

        debit(amount);
    }

    @Override
    public String accountType() {
        return "BANK";
    }
}