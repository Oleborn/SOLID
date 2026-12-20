package devforge.lsp;

import devforge.lsp.dictionary.OperationType;
import devforge.lsp.model.entity.AccountOperationEntity;
import devforge.lsp.repository.AccountOperationRepository;
import devforge.lsp.repository.AccountRepository;
import devforge.lsp.service.AcquiringFeeService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class AcquiringFeeServiceTest {

    @Autowired
    AcquiringFeeService acquiringFeeService;

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    AccountOperationRepository operationRepository;

    @Test
    void feeIsRecordedInJournal() {
        BigDecimal before = accountRepository.findById(5L).orElseThrow().getBalance();

        AccountOperationEntity op = acquiringFeeService.applyFee(5L, new BigDecimal("100.00"));

        assertThat(op.getType()).isEqualTo(OperationType.ACQUIRING_FEE);
        assertThat(op.getAmount()).isEqualByComparingTo("2.00");

        BigDecimal after = accountRepository.findById(5L).orElseThrow().getBalance();
        assertThat(before.subtract(after)).isEqualByComparingTo("2.00");

        List<AccountOperationEntity> ops = operationRepository.findByAccountIdOrderByCreatedAtDesc(5L);
        assertThat(ops).hasSize(1);
    }
}