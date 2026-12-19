package devforge.lsp.repository;

import devforge.lsp.model.entity.AbstractAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<AbstractAccountEntity, Long> {
}