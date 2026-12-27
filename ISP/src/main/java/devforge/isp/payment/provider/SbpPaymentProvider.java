package devforge.isp.payment.provider;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;
import org.springframework.stereotype.Component;

/**
 * Провайдер СБП. Поддерживает оплату, статус и возврат.
 * Заморозка, сохранение карты и рекуррентные платежи не подключены.
 *
 * <p>Поскольку интерфейс {@link PaymentProvider} требует все восемь методов,
 * провайдер вынужден предоставлять заглушки для неподдерживаемых операций.</p>
 */
@Component
public class SbpPaymentProvider implements PaymentProvider {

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

    @Override
    public void hold() {
        throw new UnsupportedOperationException("Hold is not supported by SBP");
    }

    @Override
    public void capture() {
        throw new UnsupportedOperationException("Capture is not supported by SBP");
    }

    @Override
    public void cancelHold() {
        throw new UnsupportedOperationException("Cancel hold is not supported by SBP");
    }

    @Override
    public void saveCard() {
        throw new UnsupportedOperationException("Save card is not supported by SBP");
    }

    @Override
    public void chargeRecurring() {
        throw new UnsupportedOperationException("Recurring payments are not supported by SBP");
    }
}