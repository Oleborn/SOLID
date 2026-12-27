package devforge.isp.payment.controller;

import devforge.isp.payment.dictionary.PaymentMethod;
import devforge.isp.payment.service.PaymentReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class PaymentReportController {

    private final PaymentReportService reportService;

    @PostMapping("/generate")
    public void generate(@RequestParam Long paymentId, @RequestParam PaymentMethod method) {
        reportService.generateReport(paymentId, method);
    }
}