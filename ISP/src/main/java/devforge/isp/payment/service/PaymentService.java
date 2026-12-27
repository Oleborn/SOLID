package devforge.isp.payment.service;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;
import devforge.isp.payment.exception.PaymentProviderNotFoundException;
import devforge.isp.payment.provider.Payable;
import devforge.isp.payment.provider.PaymentStatusReader;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Сервис проведения платежей и получения статуса.
 *
 * <p>После рефакторинга (блок 3.4) зависит от двух узких контрактов:
 * {@link Payable} — для проведения платежа, и
 * {@link PaymentStatusReader} — для получения статуса.
 * Широкий {@code PaymentProvider} больше не используется.</p>
 */
@Service
public class PaymentService {

    private final Map<PaymentMethod, Payable> payables;
    private final Map<PaymentMethod, PaymentStatusReader> readers;

    public PaymentService(List<Payable> payables, List<PaymentStatusReader> readers) {

        this.payables = payables.stream()
                .collect(Collectors.toMap(
                        Payable::method,
                        Function.identity()
                ));
        this.readers = readers.stream()
                .collect(Collectors.toMap(
                        PaymentStatusReader::method,
                        Function.identity()
                ));
    }

    public void pay(PaymentMethod method) {
        Payable provider = payables.get(method);
        if (provider == null) {
            throw new PaymentProviderNotFoundException("Unknown payment method: " + method);
        }
        provider.pay();
    }

    public PaymentStatus getStatus(Long paymentId, PaymentMethod method) {
        PaymentStatusReader reader = readers.get(method);
        if (reader == null) {
            throw new PaymentProviderNotFoundException("Unknown payment method: " + method);
        }
        return reader.getStatus(paymentId);
    }
}