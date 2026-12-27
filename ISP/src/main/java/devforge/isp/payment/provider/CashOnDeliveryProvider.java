package devforge.isp.payment.provider;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;
import org.springframework.stereotype.Component;

/**
 * Провайдер оплаты при получении. Поддерживает оплату и статус.
 * Автоматический возврат через платёжного провайдера
 * не предоставляется — интерфейс {@code Refundable}
 * не реализуется, заглушек нет.
 */
@Component
public class CashOnDeliveryProvider implements
        Payable,
        PaymentStatusReader {

    @Override
    public PaymentMethod method() {
        return PaymentMethod.CASH_ON_DELIVERY;
    }

    @Override
    public void pay() {
        // оплата при получении
    }

    @Override
    public PaymentStatus getStatus(Long paymentId) {
        return PaymentStatus.PAID;
    }
}