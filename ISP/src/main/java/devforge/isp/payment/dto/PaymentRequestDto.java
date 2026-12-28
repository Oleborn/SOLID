package devforge.isp.payment.dto;

import devforge.isp.payment.dictionary.PaymentMethod;

public record PaymentRequestDto(PaymentMethod method) {
}