package devforge.isp.payment.exception;

/**
 * Бизнес-исключение: автоматический возврат для указанного способа оплаты
 * недоступен.
 *
 * <p>Выбрасывается {@link devforge.isp.payment.RefundService}, когда для
 * переданного {@code PaymentMethod} нет зарегистрированного провайдера,
 * реализующего {@link devforge.isp.payment.Refundable}. Например, для
 * оплаты при получении автоматический возврат через платёжного провайдера
 * не предусмотрен.</p>
 */
public class AutomaticRefundUnavailableException extends RuntimeException {

    public AutomaticRefundUnavailableException(String message) {
        super(message);
    }
}