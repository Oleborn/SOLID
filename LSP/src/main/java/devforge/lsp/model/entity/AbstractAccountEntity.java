package devforge.lsp.model.entity;

import devforge.lsp.model.contract.Account;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Абстрактная база для всех счетов. Содержит общие поля и операцию пополнения.
 * Наследники решают, реализуют ли они {@link devforge.lsp.model.contract.WithdrawableAccount}.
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

    @Column(nullable = false, precision = 19, scale = 2)
    protected BigDecimal balance;

    protected AbstractAccountEntity(String owner, BigDecimal initialBalance) {

        if (initialBalance == null || initialBalance.signum() < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }

        this.owner = owner;
        this.balance = initialBalance;
    }

    @Override
    public void deposit(BigDecimal amount) {

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Сумма пополнения должна быть положительной");
        }

        this.balance = this.balance.add(amount);
    }
}