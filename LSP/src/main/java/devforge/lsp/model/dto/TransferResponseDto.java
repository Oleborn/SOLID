package devforge.lsp.model.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record TransferResponseDto(
        Long sourceId,
        BigDecimal sourceBalance,
        Long targetId,
        BigDecimal targetBalance
) {
}