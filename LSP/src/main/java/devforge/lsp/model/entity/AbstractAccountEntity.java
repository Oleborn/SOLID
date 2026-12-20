package devforge.lsp.model.entity;

import devforge.lsp.model.contract.Account;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Абстрактная база для всех счетов.
 * Хранит владельца и {@link Ledger} с балансом.
 */
@Entity
@Table(name = "accounts")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "account_type", discriminatorType = DiscriminatorType.STRING)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public abstract class AbstractAccountEntity implements Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String owner;

    @Embedded
    private Ledger ledger;

    protected AbstractAccountEntity(String owner, BigDecimal initialBalance) {
        this.owner = owner;
        this.ledger = new Ledger(initialBalance);
    }

    @Override
    public BigDecimal getBalance() {
        return ledger.getBalance();
    }

    @Override
    public void deposit(BigDecimal amount) {

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Сумма пополнения должна быть положительной");
        }

        ledger.credit(amount);
    }

    /**
     * Списание суммы без проверки доступности.
     * Проверка — ответственность конкретного типа счёта (withdraw).
     */
    protected void debit(BigDecimal amount) {
        ledger.debit(amount);
    }
}