package devforge.lsp.controller;

import devforge.lsp.model.dto.AcquiringFeeRequestDto;
import devforge.lsp.model.dto.AcquiringFeeResponseDto;
import devforge.lsp.model.entity.AccountOperationEntity;
import devforge.lsp.model.entity.MerchantAccountEntity;
import devforge.lsp.repository.AccountRepository;
import devforge.lsp.service.AcquiringFeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/merchants")
@RequiredArgsConstructor
public class MerchantAccountController {

    private final AcquiringFeeService acquiringFeeService;
    private final AccountRepository accountRepository;

    @PostMapping("/{id}/acquiring-fee")
    public AcquiringFeeResponseDto applyAcquiringFee(
            @PathVariable Long id,
            @RequestBody AcquiringFeeRequestDto request
    ) {

        AccountOperationEntity operation = acquiringFeeService.applyFee(id, request.grossAmount());

        MerchantAccountEntity merchant = (MerchantAccountEntity) accountRepository.findById(id).orElseThrow();
        BigDecimal feeAmount = request.grossAmount().multiply(merchant.getAcquiringFeeRate());

        return AcquiringFeeResponseDto.builder()
                .merchantId(merchant.getId())
                .grossAmount(request.grossAmount())
                .feeAmount(feeAmount)
                .newBalance(merchant.getBalance())
                .operationId(operation.getId())
                .build();
    }
}