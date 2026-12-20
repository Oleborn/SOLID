package devforge.lsp;

import devforge.lsp.model.entity.BankAccountEntity;
import devforge.lsp.model.entity.CreditAccountEntity;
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

    @Autowired InterestService interestService;
    @Autowired AccountRepository accountRepository;

    @Test
    void accruesInterestForCurrentAccount() {
        BankAccountEntity alice = (BankAccountEntity) accountRepository.findById(1L).orElseThrow();
        BigDecimal before = alice.getBalance();

        interestService.accrueDailyInterest(List.of(alice));

        assertThat(alice.getBalance()).isGreaterThan(before);
    }

    @Test
    void creditAccountIsNotBankAccount() {
        CreditAccountEntity eve = (CreditAccountEntity) accountRepository.findById(6L).orElseThrow();
        assertThat(eve).isNotInstanceOf(BankAccountEntity.class);
    }
}