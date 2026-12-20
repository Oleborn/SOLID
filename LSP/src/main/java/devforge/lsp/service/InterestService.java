package devforge.lsp.service;

import devforge.lsp.model.entity.BankAccountEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Ночное начисление процентов на счета.
 *
 * <p>Работает с коллекцией {@link BankAccountEntity} и рассчитывает,
 * что баланс любого переданного счёта неотрицательный — это инвариант
 * {@code BankAccountEntity}.</p>
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class InterestService {

    private static final BigDecimal DAILY_RATE = new BigDecimal("0.01");

    @Transactional
    public void accrueDailyInterest(List<BankAccountEntity> accounts) {

        for (BankAccountEntity account : accounts) {

            BigDecimal interest = account.getBalance().multiply(DAILY_RATE);

            // Исключаем нулевые суммы, чтобы ошибка не была связана
            // с отдельным предусловием deposit(amount > 0).
            if (interest.signum() == 0) {
                continue;
            }

            account.deposit(interest);
            log.info("Начислены проценты: счёт={}, сумма={}", account.getId(), interest);
        }
    }
}