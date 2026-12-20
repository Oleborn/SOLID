package devforge.lsp.controller;

import devforge.lsp.model.dto.AccountOperationDto;
import devforge.lsp.model.dto.AccountResponseDto;
import devforge.lsp.repository.AccountOperationRepository;
import devforge.lsp.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountRepository accountRepository;
    private final AccountOperationRepository operationRepository;

    @GetMapping
    public List<AccountResponseDto> list() {
        return accountRepository
                .findAll().stream()
                .map(AccountResponseDto::toResponse)
                .toList();
    }

    @GetMapping("/{id}/operations")
    public List<AccountOperationDto> operations(@PathVariable Long id) {
        return operationRepository.findByAccountIdOrderByCreatedAtDesc(id).stream()
                .map(AccountOperationDto::toResponse)
                .toList();
    }


}