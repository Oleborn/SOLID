package devforge.lsp.model.entity;

import devforge.lsp.model.contract.Account;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("DEPOSIT")
@Getter
@NoArgsConstructor
public class TermDepositAccountEntity extends AbstractAccountEntity {

    @Column(name = "maturity_date")
    private LocalDate maturityDate;

    public TermDepositAccountEntity(String owner, BigDecimal initialBalance, LocalDate maturityDate) {
        super(owner, initialBalance);
        this.maturityDate = maturityDate;
    }

    public void close(Account target) {

        if (LocalDate.now().isBefore(maturityDate)) {
            throw new IllegalStateException(
                    "Депозит ещё не созрел, дата погашения: " + maturityDate);
        }

        BigDecimal amount = getBalance();
        if (amount.signum() <= 0) {
            throw new IllegalStateException("Депозит уже закрыт");
        }

        target.deposit(amount);
        debit(amount);
    }

    @Override
    public String accountType() {
        return "DEPOSIT";
    }
}