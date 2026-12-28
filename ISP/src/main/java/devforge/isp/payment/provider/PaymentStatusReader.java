package devforge.isp.payment.provider;

import devforge.isp.payment.dictionary.PaymentStatus;

/**
 * Возможность получения статуса платежа.
 *
 * <p>Наследуется от {@link PaymentMethodAware}, потому что для клиентов
 * строится реестр «способ оплаты → провайдер».</p>
 */
public interface PaymentStatusReader extends PaymentMethodAware {

    PaymentStatus getStatus(Long paymentId);
}