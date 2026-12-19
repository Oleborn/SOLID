package devforge.lsp.model.dto;

import lombok.Builder;

import java.math.BigDecimal;

/**
 * Результат успешного перевода: идентификаторы и балансы обоих счетов
 * после операции.
 */
@Builder
public record TransferResultDto(
        Long sourceId,
        BigDecimal sourceBalance,
        Long targetId,
        BigDecimal targetBalance
) {
}