package devforge.lsp.model.dto;

import java.math.BigDecimal;

public record TransferRequestDto(
        Long sourceId,
        Long targetId,
        BigDecimal amount
) {
}