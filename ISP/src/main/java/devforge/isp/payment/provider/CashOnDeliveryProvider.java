package devforge.isp.payment.provider;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;
import org.springframework.stereotype.Component;

/**
 * Провайдер оплаты при получении. Поддерживает оплату и статус.
 * Автоматический возврат через платёжного провайдера не предоставляется.
 */
@Component
public class CashOnDeliveryProvider implements PaymentProvider {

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

    @Override
    public void refund(Long paymentId) {
        throw new UnsupportedOperationException("Automatic refund is not supported by cash on delivery");
    }

    @Override
    public void hold() {
        throw new UnsupportedOperationException("Hold is not supported by cash on delivery");
    }

    @Override
    public void capture() {
        throw new UnsupportedOperationException("Capture is not supported by cash on delivery");
    }

    @Override
    public void cancelHold() {
        throw new UnsupportedOperationException("Cancel hold is not supported by cash on delivery");
    }

    @Override
    public void saveCard() {
        throw new UnsupportedOperationException("Save card is not supported by cash on delivery");
    }

    @Override
    public void chargeRecurring() {
        throw new UnsupportedOperationException("Recurring payments are not supported by cash on delivery");
    }
}