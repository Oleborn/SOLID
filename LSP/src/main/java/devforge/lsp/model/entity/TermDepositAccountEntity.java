package devforge.lsp.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Срочный депозит. Снять деньги можно только после окончания срока размещения.
 *
 * <p><b>Проблема (демонстрируется в блоке 3):</b> {@link #withdraw(BigDecimal)}
 * добавляет условие «срок истёк», которого нет в контракте {@link BankAccountEntity}.
 * Наследник требует от клиента больше, чем обещал базовый тип, — это
 * <i>усиление предусловия</i>, нарушение LSP.
 */
@Entity
@DiscriminatorValue("DEPOSIT")
@Getter
@NoArgsConstructor
public class TermDepositAccountEntity extends BankAccountEntity {

    @Column(name = "maturity_date")
    private LocalDate maturityDate;

    public TermDepositAccountEntity(String owner, BigDecimal initialBalance, LocalDate maturityDate) {
        super(owner, initialBalance);
        this.maturityDate = maturityDate;
    }

    @Override
    public void withdraw(BigDecimal amount) {

        // Наследник вводит ДОПОЛНИТЕЛЬНОЕ условие, которого не было в базовом контракте
        if (LocalDate.now().isBefore(maturityDate)) {
            throw new IllegalStateException("Нельзя снять деньги с депозита до наступления срока погашения: " + maturityDate);
        }

        super.withdraw(amount);
    }

    @Override
    public String accountType() {
        return "DEPOSIT";
    }
}