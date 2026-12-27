package devforge.isp.payment.provider;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;

/**
 * Ручная тестовая реализация {@link PaymentProvider}.
 *
 * <p><b>Проблема (демонстрируется в блоке 1.3):</b> сервису
 * {@link PaymentReportService} нужен только {@code getStatus()}, но
 * тестовая реализация вынуждена предоставлять весь широкий контракт —
 * восемь методов-заглушек, которые не используются.</p>
 */
public class FakePaymentProvider implements PaymentProvider {

    @Override
    public PaymentMethod method() {
        return PaymentMethod.CARD;
    }

    @Override
    public PaymentStatus getStatus(Long paymentId) {
        return PaymentStatus.PAID;
    }

    @Override
    public void pay() {
        // тестовая реализация
    }

    @Override
    public void refund(Long paymentId) {
        // не используется
    }

    @Override
    public void hold() {
        // не используется
    }

    @Override
    public void capture() {
        // не используется
    }

    @Override
    public void cancelHold() {
        // не используется
    }

    @Override
    public void saveCard() {
        // не используется
    }

    @Override
    public void chargeRecurring() {
        // не используется
    }
}