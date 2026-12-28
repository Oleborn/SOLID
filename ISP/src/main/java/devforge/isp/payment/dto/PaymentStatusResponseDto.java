package devforge.isp.payment.dto;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;

public record PaymentStatusResponseDto(
        Long paymentId,
        PaymentMethod method,
        PaymentStatus status
) {
}