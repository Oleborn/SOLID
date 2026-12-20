package devforge.lsp.model.entity;

import devforge.lsp.exception.InsufficientFundsException;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Торговый счёт. {@link #deposit(BigDecimal)} — наследуется без изменений,
 * выполняя базовый контракт. Удержание комиссии эквайринга — отдельная
 * бизнес-операция {@link #applyAcquiringFee(BigDecimal)}, которая
 * вызывается отдельным сервисом и фиксируется в журнале операций.
 */
@Entity
@DiscriminatorValue("MERCHANT")
@Getter
@NoArgsConstructor
public class MerchantAccountEntity extends BankAccountEntity {

    @Column(name = "acquiring_fee_rate", precision = 5, scale = 4)
    private BigDecimal acquiringFeeRate;

    public MerchantAccountEntity(String owner, BigDecimal initialBalance, BigDecimal acquiringFeeRate) {

        super(owner, initialBalance);

        if (acquiringFeeRate == null || acquiringFeeRate.signum() < 0) {
            throw new IllegalArgumentException("Ставка эквайринга не может быть отрицательной");
        }

        this.acquiringFeeRate = acquiringFeeRate;
    }

    /**
     * Удержание комиссии эквайринга с суммы зачисления.
     *
     * <p>Это <b>отдельная бизнес-операция</b>, не часть {@code deposit()}.
     * Клиент явно вызывает её, зная, что комиссия будет удержана.</p>
     *
     * <p><b>Постусловие:</b> {@code balance == oldBalance - grossAmount * acquiringFeeRate}.</p>
     *
     * @param grossAmount сумма зачисления, с которой рассчитывается комиссия
     */
    public void applyAcquiringFee(BigDecimal grossAmount) {

        if (grossAmount == null || grossAmount.signum() <= 0) {
            throw new IllegalArgumentException("Сумма зачисления должна быть положительной");
        }

        BigDecimal fee = grossAmount.multiply(acquiringFeeRate);

        if (this.balance.compareTo(fee) < 0) {
            throw new InsufficientFundsException("Недостаточно средств для удержания комиссии: баланс=" + balance + ", комиссия=" + fee);
        }

        this.balance = this.balance.subtract(fee);
    }

    @Override
    public String accountType() {
        return "MERCHANT";
    }
}