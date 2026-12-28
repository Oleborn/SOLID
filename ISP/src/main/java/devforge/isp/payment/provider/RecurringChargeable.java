package devforge.isp.payment.provider;

/**
 * Возможность рекуррентных платежей — автоматического списания
 * через промежутки времени.
 *
 * <p><b>Не наследуется от {@link PaymentMethodAware}</b>: это
 * самостоятельная возможность. Не путать с {@link CardStorable} —
 * сохранение карты и рекуррентные платежи независимы: одна
 * возможность не обязательно подразумевает другую.</p>
 */
public interface RecurringChargeable {

    void chargeRecurring();
}