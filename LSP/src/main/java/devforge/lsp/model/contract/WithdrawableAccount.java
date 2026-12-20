package devforge.lsp.model.contract;

import java.math.BigDecimal;

/**
 * Счёт, с которого можно снимать средства.
 * Расширяет {@link Account}, добавляя операцию снятия и доступную сумму.
 */
public interface WithdrawableAccount extends Account {

    /**
     * Сумма, доступная для снятия в текущем состоянии счёта.
     * Для обычного счёта равна балансу.
     * Для кредитного — балансу плюс кредитный лимит.
     */
    BigDecimal getAvailable();

    /**
     * Снятие положительной суммы.
     * Предусловие: amount > 0 и amount <= getAvailable().
     * Постусловие: при успехе balance == oldBalance - amount.
     * При недостатке доступных средств выбрасывается
     * InsufficientFundsException, состояние счёта не меняется.
     */
    void withdraw(BigDecimal amount);
}