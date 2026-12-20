package devforge.lsp;

import devforge.lsp.model.entity.BankAccountEntity;
import devforge.lsp.repository.AccountRepository;
import devforge.lsp.service.InterestService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class InterestServiceTest {

    @Autowired
    InterestService interestService;
    
    @Autowired
    AccountRepository accountRepository;

    @Test
    void accruesInterestForCurrentAccount() {

        BankAccountEntity alice = (BankAccountEntity) accountRepository.findById(1L).orElseThrow();
        BigDecimal before = alice.getBalance();

        interestService.accrueDailyInterest(List.of(alice));

        assertThat(alice.getBalance()).isGreaterThan(before);
    }

    @Test
    void creditAccountShouldAccrueInterestLikeAnyBankAccount() {

        BankAccountEntity alice = (BankAccountEntity) accountRepository.findById(1L).orElseThrow();
        BankAccountEntity eve = (BankAccountEntity) accountRepository.findById(6L).orElseThrow();

        BigDecimal aliceBefore = alice.getBalance();
        BigDecimal eveBefore = eve.getBalance();

        // Клиент InterestService вправе рассчитывать: начисление пройдёт
        // для любого BankAccountEntity — это контракт базового типа.
        interestService.accrueDailyInterest(List.of(alice, eve));

        assertThat(alice.getBalance()).isGreaterThan(aliceBefore);
        assertThat(eve.getBalance()).isNotEqualByComparingTo(eveBefore);
    }
}