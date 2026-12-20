package devforge.lsp.controller;

import devforge.lsp.model.entity.BankAccountEntity;
import devforge.lsp.repository.AccountRepository;
import devforge.lsp.service.InterestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/interest")
@RequiredArgsConstructor
public class InterestController {

    private final InterestService interestService;
    private final AccountRepository accountRepository;

    @PostMapping("/accrue")
    public Map<String, Object> accrue() {

        List<BankAccountEntity> bankAccounts = accountRepository.findAll().stream()
                .filter(BankAccountEntity.class::isInstance)
                .map(BankAccountEntity.class::cast)
                .toList();

        interestService.accrueDailyInterest(bankAccounts);

        return Map.of("accrued", bankAccounts.size());
    }
}