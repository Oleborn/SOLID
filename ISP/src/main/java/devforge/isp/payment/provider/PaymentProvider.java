package devforge.isp.payment.provider;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;

/**
 * Единый интерфейс для всех платёжных провайдеров.
 *
 * <p><b>Проблема (демонстрируется в блоке 1):</b> интерфейс объединяет
 * восемь операций, которые нужны разным клиентам и поддерживаются разными
 * провайдерами не полностью. Каждая реализация вынуждена предоставлять
 * весь контракт, даже если часть операций ей недоступна.</p>
 *
 * <p>Обратите внимание: в baseline <b>нет</b> метода {@code chargeRecurring()}.
 * Он появится в блоке 1.2 как новое бизнес-требование.</p>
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
     * Рекуррентное списание (новое бизнес-требование, блок 1.2).
     */
    void chargeRecurring();
}