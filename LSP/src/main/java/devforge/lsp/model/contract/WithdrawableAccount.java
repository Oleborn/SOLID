package devforge.lsp.model.contract;

import java.math.BigDecimal;

/**
 * Счёт, с которого можно снимать средства.
 * Расширяет {@link Account}, добавляя операцию снятия.
 */
public interface WithdrawableAccount extends Account {

    /**
     * Снятие положительной суммы.
     * Предусловие: amount > 0.
     * Постусловие: при успехе balance == oldBalance - amount.
     * При недостатке средств выбрасывается InsufficientFundsException,
     * состояние счёта не меняется.
     */
    void withdraw(BigDecimal amount);
}