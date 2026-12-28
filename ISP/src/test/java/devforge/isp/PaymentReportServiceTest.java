package devforge.isp;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.provider.FakePaymentStatusReader;
import devforge.isp.payment.service.PaymentReportService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Тесты {@link PaymentReportService} с ручной тестовой реализацией
 * {@link FakePaymentStatusReader}.
 *
 * <p>После рефакторинга (блок 3.4) тест использует только узкий
 * контракт {@code PaymentStatusReader} — два метода вместо девяти.</p>
 */
class PaymentReportServiceTest {

    private final PaymentReportService service =
            new PaymentReportService(List.of(new FakePaymentStatusReader()));

    @Test
    void generatesReportForKnownPaymentMethod() {
        service.generateReport(1L, PaymentMethod.CARD);
        // Формирование отчёта не бросает исключений
    }

    @Test
    void throwsForUnknownPaymentMethod() {
        // FakePaymentStatusReader зарегистрирован только для CARD.
        // SBP — не зарегистрирован, должен упасть.
        assertThatThrownBy(() -> service.generateReport(1L, PaymentMethod.SBP))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Payment method is not supported");
    }
}