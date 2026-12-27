package devforge.isp.payment.service;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;
import devforge.isp.payment.exception.PaymentProviderNotFoundException;
import devforge.isp.payment.provider.PaymentProvider;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Сервис проведения платежей. Работает с широким интерфейсом
 * {@link PaymentProvider} и выбирает провайдера по способу оплаты.
 */
@Service
public class PaymentService {

    private final Map<PaymentMethod, PaymentProvider> providers;

    public PaymentService(List<PaymentProvider> providers) {
        this.providers = providers.stream()
                .collect(
                        Collectors.toMap(
                                PaymentProvider::method,
                                Function.identity()
                        )
                );
    }

    public void pay(PaymentMethod method) {
        PaymentProvider provider = providers.get(method);
        if (provider == null) {
            throw new PaymentProviderNotFoundException("Unknown payment method: " + method);
        }
        provider.pay();
    }

    public PaymentStatus getStatus(Long paymentId, PaymentMethod method) {
        PaymentProvider provider = providers.get(method);
        if (provider == null) {
            throw new PaymentProviderNotFoundException("Unknown payment method: " + method);
        }
        return provider.getStatus(paymentId);
    }
}