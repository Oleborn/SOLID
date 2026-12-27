package devforge.isp.payment.provider;

/**
 * Возможность проведения платежа.
 *
 * <p>Наследуется от {@link PaymentMethodAware}, потому что для клиентов
 * строится реестр «способ оплаты → провайдер».</p>
 */
public interface Payable extends PaymentMethodAware {

    void pay();
}