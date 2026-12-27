package devforge.isp.payment.service;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;
import devforge.isp.payment.provider.PaymentProvider;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Сервис формирования отчётов по платежам.
 *
 * <p><b>Проблема (демонстрируется в блоке 1.3):</b> сервису нужен только
 * {@link PaymentProvider#getStatus(Long)}, но он зависит от всего
 * широкого интерфейса {@link PaymentProvider} — включая возвраты,
 * заморозку, сохранение карты и рекуррентные платежи. Это лишняя
 * зависимость.</p>
 */
@Service
public class PaymentReportService {

    private final Map<PaymentMethod, PaymentProvider> providers;

    public PaymentReportService(List<PaymentProvider> providers) {
        this.providers = providers.stream()
                .collect(Collectors.toMap(
                        PaymentProvider::method,
                        Function.identity()
                ));
    }

    public void generateReport(Long paymentId, PaymentMethod method) {

        PaymentProvider provider = providers.get(method);

        if (provider == null) {
            throw new IllegalArgumentException(
                    "Unknown payment method: " + method
            );
        }

        PaymentStatus status = provider.getStatus(paymentId);

        // Формирование отчёта
    }
}