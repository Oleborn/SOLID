package devforge.lsp;

import devforge.lsp.exception.InsufficientFundsException;
import devforge.lsp.model.contract.WithdrawableAccount;
import devforge.lsp.model.entity.BankAccountEntity;
import devforge.lsp.model.entity.CreditAccountEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WithdrawableAccountContractTest {

    @Test
    void withdrawWithinAvailableDecreasesBalance() {
        WithdrawableAccount account = new BankAccountEntity("Alice", new BigDecimal("100.00"));
        account.withdraw(new BigDecimal("50.00"));
        assertThat(account.getBalance()).isEqualByComparingTo("50.00");
    }

    @Test
    void withdrawAboveAvailableThrowsAndKeepsState() {
        WithdrawableAccount account = new BankAccountEntity("Alice", new BigDecimal("100.00"));
        assertThatThrownBy(() -> account.withdraw(new BigDecimal("150.00")))
                .isInstanceOf(InsufficientFundsException.class);
        assertThat(account.getBalance()).isEqualByComparingTo("100.00");
    }

    @Test
    void creditAccountWithdrawWithinAvailable() {
        WithdrawableAccount account = new CreditAccountEntity(
                "Eve", BigDecimal.ZERO, new BigDecimal("5000.00"));
        account.withdraw(new BigDecimal("3000.00"));
        assertThat(account.getBalance()).isEqualByComparingTo("-3000.00");
    }

    @Test
    void creditAccountWithdrawAboveAvailableThrows() {
        WithdrawableAccount account = new CreditAccountEntity(
                "Eve", BigDecimal.ZERO, new BigDecimal("5000.00"));
        assertThatThrownBy(() -> account.withdraw(new BigDecimal("6000.00")))
                .isInstanceOf(InsufficientFundsException.class);
        assertThat(account.getBalance()).isEqualByComparingTo("0.00");
    }
}