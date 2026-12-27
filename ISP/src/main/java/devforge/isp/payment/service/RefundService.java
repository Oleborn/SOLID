package devforge.isp.payment.service;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.exception.AutomaticRefundUnavailableException;
import devforge.isp.payment.provider.Refundable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Сервис возврата средств.
 *
 * <p>Работает только с провайдерами, реализующими {@link Refundable}.
 * Spring автоматически внедряет все подходящие бины — в нашем случае
 * три: {@code CardPaymentProvider}, {@code SbpPaymentProvider},
 * {@code GiftCertificateProvider}. {@code CashOnDeliveryProvider}
 * не реализует {@code Refundable} и в список не попадает.</p>
 *
 * <p>Модель предполагает один провайдер на один {@link PaymentMethod}.
 * В системе с несколькими эквайерами на один способ оплаты потребуется
 * идентификатор конкретного провайдера в данных исходной транзакции.</p>
 */
@Service
public class RefundService {

    private final Map<PaymentMethod, Refundable> providers;

    public RefundService(List<Refundable> providers) {
        this.providers = providers.stream()
                .collect(Collectors.toMap(
                        Refundable::method,
                        Function.identity()
                ));
    }

    public void refund(Long paymentId, PaymentMethod method) {

        Refundable provider = providers.get(method);

        if (provider == null) {
            throw new AutomaticRefundUnavailableException(
                    "Automatic refund is not supported for " + method
            );
        }

        provider.refund(paymentId);
    }
}