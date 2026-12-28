package devforge.isp.payment.provider;

/**
 * Возможность сохранения платёжных данных карты.
 *
 * <p><b>Не наследуется от {@link PaymentMethodAware}</b>: это
 * самостоятельная возможность, привязанная к картам. Клиент знает,
 * что работает с картой, — реестр по способу оплаты ему не нужен.</p>
 */
public interface CardStorable {

    void saveCard();
}