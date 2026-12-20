package devforge.lsp.model.entity;

import devforge.lsp.exception.InsufficientFundsException;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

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

    public void applyAcquiringFee(BigDecimal grossAmount) {

        if (grossAmount == null || grossAmount.signum() <= 0) {
            throw new IllegalArgumentException("Сумма зачисления должна быть положительной");
        }

        BigDecimal fee = grossAmount.multiply(acquiringFeeRate);

        if (getBalance().compareTo(fee) < 0) {
            throw new InsufficientFundsException(
                    "Недостаточно средств для удержания комиссии: баланс=" + getBalance() + ", комиссия=" + fee);
        }

        debit(fee);
    }

    @Override
    public String accountType() {
        return "MERCHANT";
    }
}