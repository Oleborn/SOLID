package devforge.isp.payment.dto;

import devforge.isp.payment.dictionary.PaymentMethod;

public record PaymentResponseDto(PaymentMethod method, String status) {
}