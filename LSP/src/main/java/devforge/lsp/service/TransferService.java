package devforge.lsp.service;

import devforge.lsp.model.dto.TransferResultDto;
import devforge.lsp.model.entity.BankAccountEntity;
import devforge.lsp.repository.AccountRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * Сервис переводов. Работает с базовым типом {@link BankAccountEntity}
 * и не знает конкретных реализаций.
 *
 * <p>Вступление (блок 1) показывает: с {@code CurrentAccount} сервис работает,
 * а с {@code TermDepositAccount} падает с HTTP 500. Причина будет раскрыта
 * в блоке 3 (усиление предусловия в {@code TermDepositAccount.withdraw()}).
 */
@Service
@RequiredArgsConstructor
public class TransferService {

    private final AccountRepository accountRepository;

    @Transactional
    public TransferResultDto transfer(Long sourceId, Long targetId, BigDecimal amount) {

        BankAccountEntity source = accountRepository.findById(sourceId)
                .orElseThrow(() -> new EntityNotFoundException("Счёт-источник не найден: " + sourceId));

        BankAccountEntity target = accountRepository.findById(targetId)
                .orElseThrow(() -> new EntityNotFoundException("Счёт-получатель не найден: " + targetId));

        source.withdraw(amount);
        target.deposit(amount);

        return TransferResultDto.builder()
                .targetId(targetId)
                .targetBalance(target.getBalance())
                .sourceId(sourceId)
                .sourceBalance(source.getBalance())
                .build();
    }
}