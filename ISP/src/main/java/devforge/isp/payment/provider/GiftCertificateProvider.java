package devforge.isp.payment.provider;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;
import org.springframework.stereotype.Component;

/**
 * Провайдер подарочных сертификатов. Поддерживает оплату, статус
 * и возврат. Заморозка, сохранение карты и рекуррентные платежи
 * не поддерживаются — заглушек нет.
 */
@Component
public class GiftCertificateProvider implements
        Payable,
        PaymentStatusReader,
        Refundable {

    @Override
    public PaymentMethod method() {
        return PaymentMethod.GIFT_CERTIFICATE;
    }

    @Override
    public void pay() {
        // оплата сертификатом
    }

    @Override
    public PaymentStatus getStatus(Long paymentId) {
        return PaymentStatus.PAID;
    }

    @Override
    public void refund(Long paymentId) {
        // возврат на сертификат
    }
}