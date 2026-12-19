package devforge.lsp.exception;

/**
 * Бизнес-исключение: счёт-источник не поддерживает снятие средств
 * в текущем состоянии.
 */
public class SourceNotWithdrawableException extends RuntimeException {
    public SourceNotWithdrawableException(String message) {
        super(message);
    }
}