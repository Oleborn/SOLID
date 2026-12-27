package devforge.isp.payment.provider;

/**
 * Возможность возврата средств.
 *
 * <p>Наследуется от {@link PaymentMethodAware}, потому что для клиентов
 * строится реестр «способ оплаты → провайдер».</p>
 */
public interface Refundable extends PaymentMethodAware {

    void refund(Long paymentId);
}