package devforge.lsp.model.entity;

import devforge.lsp.exception.InsufficientFundsException;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;


import java.math.BigDecimal;

/**
 * Базовый банковский счёт.
 *
 * <p><b>Контракт типа (Javadoc):</b>
 * <ul>
 *   <li>{@code deposit(amount)} принимает положительную сумму и увеличивает баланс
 *       ровно на {@code amount}. Других исходов у операции нет.</li>
 *   <li>{@code withdraw(amount)} принимает положительную сумму.
 *       <ul>
 *         <li>если денег достаточно — снимает ровно {@code amount};</li>
 *         <li>если денег недостаточно — выбрасывает {@link InsufficientFundsException}
 *             и <b>не меняет</b> состояние счёта;</li>
 *         <li>других причин отказа контракт не предусматривает.</li>
 *       </ul>
 *   </li>
 *   <li>Инвариант: {@code balance} никогда не бывает отрицательным.</li>
 *   <li>{@code getBalance()} никогда не возвращает {@code null}.</li>
 * </ul>
 *
 * <p>Клиент, работающий с типом {@code BankAccount}, вправе рассчитывать на эти
 * гарантии для <b>любого</b> переданного объекта, который является
 * {@code BankAccount}.
 */
@Entity
@Table(name = "accounts")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "account_type", discriminatorType = DiscriminatorType.STRING)
@DiscriminatorValue("BANK")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BankAccountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String owner;

    /**
     * Баланс счёта. Объявлен {@code protected}, чтобы наследники могли
     * напрямую менять его значение (это важно для демонстрации нарушения
     * инварианта в блоке 5).
     */
    @Column(nullable = false, precision = 19, scale = 2)
    protected BigDecimal balance;

    public BankAccountEntity(String owner, BigDecimal initialBalance) {
        if (initialBalance == null || initialBalance.signum() < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }
        this.owner = owner;
        this.balance = initialBalance;
    }

    /**
     * Пополнение счёта на положительную сумму.
     *
     * <p><b>Постусловие:</b> {@code balance == oldBalance + amount}.
     */
    public void deposit(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Сумма пополнения должна быть положительной");
        }
        this.balance = this.balance.add(amount);
    }

    /**
     * Снятие положительной суммы.
     *
     * <p><b>Предусловие клиента:</b> {@code amount > 0}.
     * <p><b>Постусловие:</b> при успехе {@code balance == oldBalance - amount}.
     * <p><b>Исключение:</b> при недостатке средств выбрасывается
     * {@link InsufficientFundsException}, состояние счёта не меняется.
     */
    public void withdraw(BigDecimal amount) {

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Сумма снятия должна быть положительной");
        }

        if (this.balance.compareTo(amount) < 0) {
            throw new InsufficientFundsException("Недостаточно средств: баланс=" + balance + ", запрошено=" + amount);
        }

        this.balance = this.balance.subtract(amount);
    }

    /**
     * Возвращает читаемое имя типа счёта. Реализуется в наследниках,
     * чтобы не зависеть от Hibernate-прокси при сериализации.
     */
    public String accountType() {
        return "BANK";
    }
}