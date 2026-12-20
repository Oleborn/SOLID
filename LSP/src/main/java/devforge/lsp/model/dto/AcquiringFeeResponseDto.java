package devforge.lsp.model.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record AcquiringFeeResponseDto(
        Long merchantId,
        BigDecimal grossAmount,
        BigDecimal feeAmount,
        BigDecimal newBalance,
        Long operationId
) {
}