package devforge.isp.payment.controller;

import devforge.isp.payment.dto.RefundRequestDto;
import devforge.isp.payment.dto.RefundResponseDto;
import devforge.isp.payment.service.RefundService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/refunds")
@RequiredArgsConstructor
public class RefundController {

    private final RefundService refundService;

    @PostMapping
    public RefundResponseDto refund(@RequestBody RefundRequestDto request) {
        refundService.refund(request.paymentId(), request.method());
        return new RefundResponseDto(request.paymentId(), request.method(), "REFUNDED");
    }
}