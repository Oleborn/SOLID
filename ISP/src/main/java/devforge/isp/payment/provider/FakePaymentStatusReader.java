package devforge.isp.payment.provider;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;

/**
 * Ручная тестовая реализация {@link PaymentStatusReader}.
 *
 * <p>Заменяет {@code FakePaymentProvider} из блока 1.3. Вместо реализации
 * всего широкого {@code PaymentProvider} (девять методов, семь заглушек)
 * предоставляет только необходимый контракт — два метода:
 * {@link #method()} и {@link #getStatus(Long)}.</p>
 */
public class FakePaymentStatusReader implements PaymentStatusReader {

    @Override
    public PaymentMethod method() {
        return PaymentMethod.CARD;
    }

    @Override
    public PaymentStatus getStatus(Long paymentId) {
        return PaymentStatus.PAID;
    }
}