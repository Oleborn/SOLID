package devforge.isp.payment.controller;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.dictionary.PaymentStatus;
import devforge.isp.payment.dto.PaymentRequestDto;
import devforge.isp.payment.dto.PaymentResponseDto;
import devforge.isp.payment.dto.PaymentStatusResponseDto;
import devforge.isp.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public PaymentResponseDto pay(@RequestBody PaymentRequestDto request) {
        paymentService.pay(request.method());
        return new PaymentResponseDto(request.method(), "PAID");
    }

    @GetMapping("/{paymentId}/status")
    public PaymentStatusResponseDto status(
            @PathVariable Long paymentId,
            @RequestParam PaymentMethod method) {
        PaymentStatus status = paymentService.getStatus(paymentId, method);
        return new PaymentStatusResponseDto(paymentId, method, status);
    }
}