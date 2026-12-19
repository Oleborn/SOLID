package devforge.lsp.model.entity;

import devforge.lsp.model.contract.Account;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Срочный депозит. Снять деньги напрямую нельзя — только закрыть после
 * наступления срока погашения и перевести сумму на целевой счёт.
 */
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

    /**
     * Закрытие депозита после наступления срока погашения.
     * Переводит всю сумму депозита на целевой счёт.
     *
     * Предусловие: срок погашения наступил.
     * Постусловие: баланс депозита стал 0, баланс целевого счёта
     * увеличился на сумму депозита.
     */
    public void close(Account target) {

        if (LocalDate.now().isBefore(maturityDate)) {
            throw new IllegalStateException("Депозит ещё не созрел, дата погашения: " + maturityDate);
        }

        if (this.balance.signum() <= 0) {
            throw new IllegalStateException("Депозит уже закрыт");
        }

        target.deposit(this.balance);
        this.balance = BigDecimal.ZERO;
    }

    @Override
    public String accountType() {
        return "DEPOSIT";
    }
}