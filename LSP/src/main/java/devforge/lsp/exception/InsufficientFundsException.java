package devforge.lsp.exception;

/**
 * Исключение, выбрасываемое при попытке снять со счёта сумму,
 * превышающую доступные средства.
 *
 * <p>Согласно контракту {@code BankAccount.withdraw(amount)}:
 * если средств недостаточно, операция должна завершиться этим исключением
 * <b>без изменения состояния счёта</b>.
 */
public class InsufficientFundsException extends RuntimeException {

    public InsufficientFundsException(String message) {
        super(message);
    }
}