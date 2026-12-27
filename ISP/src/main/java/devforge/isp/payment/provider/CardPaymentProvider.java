package devforge.isp.payment.provider;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;
import org.springframework.stereotype.Component;

/**
 * Провайдер банковских карт. Поддерживает все операции: оплату, статус,
 * возврат, заморозку, списание, отмену заморозки, сохранение карты
 * и рекуррентные платежи.
 */
@Component
public class CardPaymentProvider implements PaymentProvider {

    @Override
    public PaymentMethod method() {
        return PaymentMethod.CARD;
    }

    @Override
    public void pay() {
        // проведение платежа по карте
    }

    @Override
    public PaymentStatus getStatus(Long paymentId) {
        return PaymentStatus.PAID;
    }

    @Override
    public void refund(Long paymentId) {
        // возврат по карте
    }

    @Override
    public void hold() {
        // заморозка суммы
    }

    @Override
    public void capture() {
        // списание замороженной суммы
    }

    @Override
    public void cancelHold() {
        // отмена заморозки
    }

    @Override
    public void saveCard() {
        // сохранение платёжных данных карты
    }

    @Override
    public void chargeRecurring() {
        // рекуррентное списание по сохранённой карте
    }
}