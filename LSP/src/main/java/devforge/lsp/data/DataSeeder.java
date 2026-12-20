package devforge.lsp.data;

import devforge.lsp.model.entity.*;
import devforge.lsp.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final AccountRepository accountRepository;

    @Override
    public void run(String... args) {
        if (accountRepository.count() > 0) {
            return;
        }

        CurrentAccountEntity alice = new CurrentAccountEntity("Alice", new BigDecimal("1000.00"));
        CurrentAccountEntity bob   = new CurrentAccountEntity("Bob",   new BigDecimal("500.00"));
        TermDepositAccountEntity charlie = new TermDepositAccountEntity(
                "Charlie", new BigDecimal("5000.00"), LocalDate.now().plusDays(30));
        TermDepositAccountEntity dave = new TermDepositAccountEntity(
                "Dave", new BigDecimal("3000.00"), LocalDate.now().minusDays(1));
        MerchantAccountEntity shop = new MerchantAccountEntity(
                "Shop LLC", new BigDecimal("1000.00"), new BigDecimal("0.02"));

        CreditAccountEntity eve = new CreditAccountEntity(
                "Eve", BigDecimal.ZERO, new BigDecimal("5000.00"));
        eve.withdraw(new BigDecimal("3000.00")); // баланс становится -3000.00

        accountRepository.saveAll(List.of(alice, bob, charlie, dave, shop, eve));
    }
}