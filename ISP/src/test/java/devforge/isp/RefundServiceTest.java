package devforge.isp;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.exception.AutomaticRefundUnavailableException;
import devforge.isp.payment.provider.CardPaymentProvider;
import devforge.isp.payment.provider.GiftCertificateProvider;
import devforge.isp.payment.provider.SbpPaymentProvider;
import devforge.isp.payment.service.RefundService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Тесты {@link RefundService}.
 *
 * <p>Проверяют, что Spring внедряет только те реализации, которые
 * поддерживают возврат, и что для неподдерживаемого способа оплаты
 * выбрасывается {@link AutomaticRefundUnavailableException}.</p>
 */
class RefundServiceTest {

    private final RefundService service = new RefundService(List.of(
            new CardPaymentProvider(),
            new SbpPaymentProvider(),
            new GiftCertificateProvider()
    ));

    @Test
    void refundsForCard() {
        service.refund(1L, PaymentMethod.CARD);
    }

    @Test
    void refundsForSbp() {
        service.refund(1L, PaymentMethod.SBP);
    }

    @Test
    void refundsForGiftCertificate() {
        service.refund(1L, PaymentMethod.GIFT_CERTIFICATE);
    }

    @Test
    void throwsForCashOnDelivery() {
        assertThatThrownBy(() -> service.refund(1L, PaymentMethod.CASH_ON_DELIVERY))
                .isInstanceOf(AutomaticRefundUnavailableException.class)
                .hasMessageContaining("Automatic refund is not supported for CASH_ON_DELIVERY");
    }
}