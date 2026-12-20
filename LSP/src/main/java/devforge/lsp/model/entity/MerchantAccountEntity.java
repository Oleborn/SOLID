package devforge.lsp.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Торговый счёт. При каждом зачислении удерживается комиссия эквайринга.
 *
 * <p><b>Проблема (демонстрируется в блоке 4):</b> {@link #deposit(BigDecimal)}
 * переопределён так, что на баланс зачисляется сумма за вычетом комиссии.
 * Базовый контракт {@link BankAccountEntity#deposit(BigDecimal)} обещает
 * «баланс увеличится ровно на {@code amount}».
 * Наследник обещает меньше — это <i>ослабление постусловия</i>, нарушение LSP.</p>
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
     * ПРОБЛЕМНОЕ переопределение: зачисляем меньше, чем просил клиент.
     * Клиент передал 100, а на баланс пришло 98. Метод сообщает об успехе.
     */
    @Override
    public void deposit(BigDecimal amount) {
        BigDecimal fee = amount.multiply(acquiringFeeRate);
        BigDecimal net = amount.subtract(fee);
        super.deposit(net);  // ← кредитуем net, а не amount
    }

    @Override
    public String accountType() {
        return "MERCHANT";
    }
}