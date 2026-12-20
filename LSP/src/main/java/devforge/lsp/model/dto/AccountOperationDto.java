package devforge.lsp.model.dto;

import devforge.lsp.model.entity.AccountOperationEntity;

import java.math.BigDecimal;
import java.time.Instant;

public record AccountOperationDto(
        Long id,
        Long accountId,
        String type,
        BigDecimal amount,
        String description,
        Instant createdAt
) {

    public static AccountOperationDto toResponse(AccountOperationEntity entity) {
        return new AccountOperationDto(
                entity.getId(),
                entity.getAccountId(),
                entity.getType().name(),
                entity.getAmount(),
                entity.getDescription(),
                entity.getCreatedAt()
        );
    }
}