package devforge.lsp;

import devforge.lsp.exception.InsufficientFundsException;
import devforge.lsp.model.entity.BankAccountEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BankAccountInvariantTest {

    @Test
    void bankAccountNeverGoesNegative() {
        BankAccountEntity account = new BankAccountEntity("Alice", new BigDecimal("100.00"));

        assertThatThrownBy(() -> account.withdraw(new BigDecimal("150.00")))
                .isInstanceOf(InsufficientFundsException.class);
        assertThat(account.getBalance()).isEqualByComparingTo("100.00");
    }

    @Test
    void bankAccountAvailableEqualsBalance() {
        BankAccountEntity account = new BankAccountEntity("Alice", new BigDecimal("100.00"));

        assertThat(account.getAvailable()).isEqualByComparingTo("100.00");
    }
}