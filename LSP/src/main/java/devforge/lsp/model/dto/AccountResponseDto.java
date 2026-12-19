package devforge.lsp.model.dto;

import devforge.lsp.model.entity.BankAccountEntity;

import java.math.BigDecimal;

public record AccountResponseDto(
        Long id,
        String type,
        String owner,
        BigDecimal balance
) {

    public static AccountResponseDto toResponse(BankAccountEntity entity) {
        return new AccountResponseDto(
                entity.getId(),
                entity.accountType(),
                entity.getOwner(),
                entity.getBalance()
        );
    }
}