package devforge.isp.payment.dto;

import devforge.isp.payment.dictionary.PaymentMethod;

public record RefundResponseDto(Long paymentId, PaymentMethod method, String status) {
}