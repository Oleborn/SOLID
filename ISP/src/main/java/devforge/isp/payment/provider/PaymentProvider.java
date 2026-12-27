package devforge.isp.payment.provider;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;

/**
 * Единый интерфейс для всех платёжных провайдеров.
 *
 * <p><b>Проблема:</b> интерфейс объединяет
 * восемь операций, которые нужны разным клиентам и поддерживаются разными
 * провайдерами не полностью. Каждая реализация вынуждена предоставлять
 * весь контракт, даже если часть операций ей недоступна.</p>
 *
 */
public interface PaymentProvider {

    PaymentMethod method();

    void pay();

    PaymentStatus getStatus(Long paymentId);

    void refund(Long paymentId);

    void hold();

    void capture();

    void cancelHold();

    void saveCard();

    /**
     * Рекуррентное списание.
     */
    void chargeRecurring();
}