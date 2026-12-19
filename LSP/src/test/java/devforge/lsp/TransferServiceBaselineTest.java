package devforge.lsp;

import devforge.lsp.model.dto.TransferResultDto;
import devforge.lsp.service.TransferService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@SpringBootTest
@Transactional
class TransferServiceBaselineTest {

    @Autowired
    TransferService transferService;

    @Test
    void transferFromCurrentAccount_works() {
        TransferResultDto result = transferService.transfer(
                1L, 2L, new BigDecimal("100"));

        assertThat(result.sourceBalance()).isEqualByComparingTo("900.00");
        assertThat(result.targetBalance()).isEqualByComparingTo("600.00");
    }

    @Test
    void transferFromTermDepositAccount_shouldFollowBankAccountContract() {
        // По контракту BankAccountEntity любой банковский счёт может быть источником перевода.
        // TermDepositAccountEntity наследуется от BankAccountEntity — значит, тоже должен.
        assertDoesNotThrow(() -> transferService.transfer(
                        3L,
                        2L,
                        new BigDecimal("100")
                )
        );
    }
}