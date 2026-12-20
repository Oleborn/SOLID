package devforge.lsp.service;

import devforge.lsp.dictionary.OperationType;
import devforge.lsp.exception.SourceNotWithdrawableException;
import devforge.lsp.model.entity.AbstractAccountEntity;
import devforge.lsp.model.entity.AccountOperationEntity;
import devforge.lsp.model.entity.MerchantAccountEntity;
import devforge.lsp.repository.AccountOperationRepository;
import devforge.lsp.repository.AccountRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * Сервис удержания комиссии эквайринга.
 *
 * <p>Комиссия — отдельная бизнес-операция. Она вызывается явно, а не
 * «прячется» в {@code deposit()}. Каждое удержание фиксируется в журнале
 * операций.</p>
 */
@Service
@RequiredArgsConstructor
public class AcquiringFeeService {

    private final AccountRepository accountRepository;
    private final AccountOperationRepository operationRepository;

    @Transactional
    public AccountOperationEntity applyFee(Long merchantId, BigDecimal grossAmount) {

        AbstractAccountEntity entity = accountRepository.findById(merchantId)
                .orElseThrow(
                        () -> new EntityNotFoundException("Счёт не найден: " + merchantId)
                );

        if (!(entity instanceof MerchantAccountEntity merchant)) {
            throw new SourceNotWithdrawableException("Счёт " + merchantId + " (" + entity.accountType() + ") не является торговым");
        }

        merchant.applyAcquiringFee(grossAmount);

        BigDecimal fee = grossAmount.multiply(merchant.getAcquiringFeeRate());

        AccountOperationEntity operation = AccountOperationEntity.builder()
                .accountId(merchantId)
                .amount(fee)
                .type(OperationType.ACQUIRING_FEE)
                .description("Удержана комиссия эквайринга с суммы " + grossAmount)
                .build();

        return operationRepository.save(operation);
    }
}