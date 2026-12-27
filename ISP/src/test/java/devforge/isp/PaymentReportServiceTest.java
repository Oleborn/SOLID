package devforge.isp;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.provider.FakePaymentProvider;
import devforge.isp.payment.service.PaymentReportService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Тесты {@link PaymentReportService} с ручной тестовой реализацией
 * {@link FakePaymentProvider}.
 *
 * <p>Демонстрирует проблему: сервису нужен только {@code getStatus()},
 * но тестовая реализация вынуждена предоставлять весь широкий контракт.</p>
 */
class PaymentReportServiceTest {

    private final PaymentReportService service =
            new PaymentReportService(List.of(new FakePaymentProvider()));

    @Test
    void generatesReportForKnownPaymentMethod() {
        service.generateReport(1L, PaymentMethod.CARD);
        // Формирование отчёта не бросает исключений
    }

    @Test
    void throwsForUnknownPaymentMethod() {
        assertThatThrownBy(() -> service.generateReport(1L, PaymentMethod.SBP))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Unknown payment method");
    }
}