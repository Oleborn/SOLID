package devforge.lsp;

import devforge.lsp.exception.InsufficientFundsException;
import devforge.lsp.model.entity.BankAccountEntity;
import devforge.lsp.model.entity.CreditAccountEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CreditAccountInvariantTest {

    @Test
    void creditAccountAllowsNegativeBalanceWithinLimit() {
        CreditAccountEntity credit = new CreditAccountEntity(
                "Eve", BigDecimal.ZERO, new BigDecimal("5000.00"));

        credit.withdraw(new BigDecimal("3000.00"));

        assertThat(credit.getBalance()).isEqualByComparingTo("-3000.00");
        assertThat(credit.getAvailable()).isEqualByComparingTo("2000.00");
    }

    @Test
    void creditAccountDoesNotExceedCreditLimit() {
        CreditAccountEntity credit = new CreditAccountEntity(
                "Eve", BigDecimal.ZERO, new BigDecimal("5000.00"));

        assertThatThrownBy(() -> credit.withdraw(new BigDecimal("6000.00")))
                .isInstanceOf(InsufficientFundsException.class);
        assertThat(credit.getBalance()).isEqualByComparingTo("0.00");
    }

    @Test
    void creditAccountIsNotBankAccount() {
        CreditAccountEntity credit = new CreditAccountEntity(
                "Eve", BigDecimal.ZERO, new BigDecimal("5000.00"));

        assertThat(credit).isNotInstanceOf(BankAccountEntity.class);
    }
}