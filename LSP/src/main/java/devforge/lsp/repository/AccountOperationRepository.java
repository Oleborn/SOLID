package devforge.lsp.repository;

import devforge.lsp.model.entity.AccountOperationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountOperationRepository extends JpaRepository<AccountOperationEntity, Long> {

    List<AccountOperationEntity> findByAccountIdOrderByCreatedAtDesc(Long accountId);
}