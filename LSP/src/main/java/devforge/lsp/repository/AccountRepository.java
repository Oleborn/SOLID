package devforge.lsp.repository;

import devforge.lsp.model.entity.BankAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<BankAccountEntity, Long> {
}