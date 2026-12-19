package devforge.lsp.model.contract;

import java.math.BigDecimal;

/**
 * Общий контракт банковского счёта: пополнение и получение баланса.
 * Не гарантирует возможность снятия средств — это отдельная возможность.
 */
public interface Account {

    Long getId();

    String getOwner();

    BigDecimal getBalance();

    /**
     * Тип счёта для отображения в API.
     */
    String accountType();

    /**
     * Пополнение на положительную сумму.
     * Постусловие: balance == oldBalance + amount.
     */
    void deposit(BigDecimal amount);
}