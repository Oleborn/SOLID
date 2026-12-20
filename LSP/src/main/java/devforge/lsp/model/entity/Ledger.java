package devforge.lsp.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Компонент хранения баланса счёта.
 * Инкапсулирует баланс и базовые операции его изменения.
 * Наследники не могут произвольно менять баланс — только через
 * {@link #credit(BigDecimal)} и {@link #debit(BigDecimal)}.
 */
@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Ledger {

    @Column(name = "balance", nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    public Ledger(BigDecimal initialBalance) {
        if (initialBalance == null || initialBalance.signum() < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }
        this.balance = initialBalance;
    }

    void credit(BigDecimal amount) {
        this.balance = this.balance.add(amount);
    }

    void debit(BigDecimal amount) {
        this.balance = this.balance.subtract(amount);
    }
}