package devforge.lsp;

import devforge.lsp.model.entity.MerchantAccountEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Контрактный тест базового {@link BankAccountEntity}, запущенный
 * на наследнике {@link MerchantAccountEntity}.
 *
 * <p>Любой {@code BankAccountEntity} обязан выполнять контракт:
 * после {@code deposit(amount)} баланс увеличивается ровно на {@code amount}.</p>
 */
class MerchantDepositContractTest {

    @Test
    void depositMustIncreaseBalanceByExactlyAmount() {

        MerchantAccountEntity merchant = new MerchantAccountEntity(
                "Shop LLC",
                new BigDecimal("1000.00"),
                new BigDecimal("0.02")
        );

        merchant.deposit(new BigDecimal("100.00"));

        // Базовый контракт: баланс должен стать 1100.00.
        // Фактически: 1098.00 — комиссия 2% «исчезла» без следа.
        assertThat(merchant.getBalance()).isEqualByComparingTo("1100.00");
    }

    @Test
    void depositIsNowBaseContract() {
        MerchantAccountEntity merchant = new MerchantAccountEntity(
                "Shop LLC", new BigDecimal("1000.00"), new BigDecimal("0.02"));

        merchant.deposit(new BigDecimal("100.00"));

        assertThat(merchant.getBalance()).isEqualByComparingTo("1100.00");
    }

    @Test
    void applyingAcquiringFeeDecreasesBalanceByFeeAmount() {
        MerchantAccountEntity merchant = new MerchantAccountEntity(
                "Shop LLC", new BigDecimal("1000.00"), new BigDecimal("0.02"));

        merchant.deposit(new BigDecimal("100.00"));           // → 1100.00
        merchant.applyAcquiringFee(new BigDecimal("100.00")); // -2 → 1098.00

        assertThat(merchant.getBalance()).isEqualByComparingTo("1098.00");
    }
}