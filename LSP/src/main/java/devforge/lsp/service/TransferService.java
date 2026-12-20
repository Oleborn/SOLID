package devforge.lsp.service;

import devforge.lsp.exception.SourceNotWithdrawableException;
import devforge.lsp.model.contract.Account;
import devforge.lsp.model.contract.WithdrawableAccount;
import devforge.lsp.model.dto.TransferResultDto;
import devforge.lsp.model.entity.AbstractAccountEntity;
import devforge.lsp.repository.AccountRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * Сервис переводов. Источник перевода — {@link WithdrawableAccount},
 * получатель — {@link Account}. Депозит как источник теперь отсекается
 * на уровне типов.
 */
@Service
@RequiredArgsConstructor
public class TransferService {

    private final AccountRepository accountRepository;

    /**
     * HTTP-фасад: принимает идентификаторы, делает lookup и проверку
     * возможности снятия на границе приложения.
     */
    @Transactional
    public TransferResultDto transfer(Long sourceId, Long targetId, BigDecimal amount) {

        AbstractAccountEntity sourceEntity = accountRepository.findById(sourceId)
                .orElseThrow(() -> new EntityNotFoundException("Счёт-источник не найден: " + sourceId));

        AbstractAccountEntity targetEntity = accountRepository.findById(targetId)
                .orElseThrow(() -> new EntityNotFoundException("Счёт-получатель не найден: " + targetId));

        if (!(sourceEntity instanceof WithdrawableAccount withdrawableSource)) {

            throw new SourceNotWithdrawableException(
                    "Счёт-источник " + sourceId + " (" + sourceEntity.accountType() + ") не поддерживает снятие средств");
        }

        return executeTransfer(withdrawableSource, targetEntity, amount);
    }

    /**
     * Ядро перевода с типобезопасной сигнатурой:
     * источник — обязательно {@link WithdrawableAccount},
     * получатель — любой {@link Account}.
     */
    @Transactional
    public TransferResultDto executeTransfer(
            WithdrawableAccount source,
            Account target,
            BigDecimal amount
    ) {

        source.withdraw(amount);
        target.deposit(amount);

        return new TransferResultDto(
                source.getId(),
                source.getBalance(),
                target.getId(),
                target.getBalance()
        );
    }
}