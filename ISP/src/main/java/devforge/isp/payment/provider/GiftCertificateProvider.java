package devforge.isp.payment.provider;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;
import org.springframework.stereotype.Component;

/**
 * Провайдер подарочных сертификатов. Поддерживает оплату, статус и возврат.
 * Заморозка и сохранение карты не поддерживаются.
 */
@Component
public class GiftCertificateProvider implements PaymentProvider {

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

    @Override
    public void hold() {
        throw new UnsupportedOperationException("Hold is not supported by gift certificate");
    }

    @Override
    public void capture() {
        throw new UnsupportedOperationException("Capture is not supported by gift certificate");
    }

    @Override
    public void cancelHold() {
        throw new UnsupportedOperationException("Cancel hold is not supported by gift certificate");
    }

    @Override
    public void saveCard() {
        throw new UnsupportedOperationException("Save card is not supported by gift certificate");
    }

    @Override
    public void chargeRecurring() {
        throw new UnsupportedOperationException("Recurring payments are not supported by gift certificate");
    }
}