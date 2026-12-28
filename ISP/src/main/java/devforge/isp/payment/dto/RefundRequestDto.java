package devforge.isp.payment.dto;

import devforge.isp.payment.dictionary.PaymentMethod;

public record RefundRequestDto(Long paymentId, PaymentMethod method) {
}