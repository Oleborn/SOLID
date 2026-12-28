package devforge.isp.payment.exception;

public class PaymentProviderNotFoundException extends RuntimeException {

    public PaymentProviderNotFoundException(String message) {
        super(message);
    }

}