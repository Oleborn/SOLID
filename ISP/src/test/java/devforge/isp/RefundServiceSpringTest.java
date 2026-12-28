package devforge.isp;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.provider.Refundable;
import devforge.isp.payment.service.RefundService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class RefundServiceSpringTest {

    @Autowired
    RefundService refundService;

    @Autowired
    java.util.List<Refundable> refundables;

    @Test
    void springInjectsOnlyRefundableProviders() {
        // Три бина: Card, SBP, Gift. CashOnDelivery не реализует Refundable.
        assertThat(refundables).hasSize(3);
        assertThat(refundables)
                .extracting(Refundable::method)
                .containsExactlyInAnyOrder(
                        PaymentMethod.CARD,
                        PaymentMethod.SBP,
                        PaymentMethod.GIFT_CERTIFICATE
                );
    }
}