package devforge.isp.payment.service;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;
import devforge.isp.payment.provider.PaymentStatusReader;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Сервис формирования отчётов по платежам.
 *
 * <p>После рефакторинга (блок 3.4) зависит только от
 * {@link PaymentStatusReader} — специализированного контракта
 * с одним методом {@link PaymentStatusReader#getStatus(Long)}.
 * Широкий {@code PaymentProvider} больше не используется.</p>
 *
 * <p>Внедрение коллекции и построение реестра по способу оплаты —
 * тот же паттерн, что и в {@link PaymentService}.</p>
 */
@Service
public class PaymentReportService {

    private final Map<PaymentMethod, PaymentStatusReader> readers;

    public PaymentReportService(List<PaymentStatusReader> readers) {
        this.readers = readers.stream()
                .collect(Collectors.toMap(
                        PaymentStatusReader::method,
                        Function.identity()
                ));
    }

    public void generateReport(Long paymentId, PaymentMethod method) {

        PaymentStatusReader reader = readers.get(method);

        if (reader == null) {
            throw new IllegalArgumentException(
                    "Payment method is not supported: " + method
            );
        }

        PaymentStatus status = reader.getStatus(paymentId);

        // Формирование отчёта
    }
}