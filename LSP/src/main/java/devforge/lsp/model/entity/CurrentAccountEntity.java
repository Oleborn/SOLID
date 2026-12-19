package devforge.lsp.model.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Обычный текущий счёт. Поведение полностью соответствует контракту
 * {@link BankAccountEntity}.
 */
@Entity
@DiscriminatorValue("CURRENT")
@NoArgsConstructor
public class CurrentAccountEntity extends BankAccountEntity {

    public CurrentAccountEntity(String owner, BigDecimal initialBalance) {
        super(owner, initialBalance);
    }

    @Override
    public String accountType() {
        return "CURRENT";
    }
}