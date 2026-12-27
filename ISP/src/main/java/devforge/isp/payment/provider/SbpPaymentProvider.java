package devforge.isp.payment.provider;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;
import org.springframework.stereotype.Component;

/**
 * Провайдер СБП. Поддерживает оплату, статус и возврат.
 * Заморозка, сохранение карты и рекуррентные платежи
 * не поддерживаются — и соответствующие интерфейсы
 * не реализуются. Заглушек нет.
 */
@Component
public class SbpPaymentProvider implements
        Payable,
        PaymentStatusReader,
        Refundable {

    @Override
    public PaymentMethod method() {
        return PaymentMethod.SBP;
    }

    @Override
    public void pay() {
        // проведение платежа через СБП
    }

    @Override
    public PaymentStatus getStatus(Long paymentId) {
        return PaymentStatus.PAID;
    }

    @Override
    public void refund(Long paymentId) {
        // возврат через СБП
    }
}