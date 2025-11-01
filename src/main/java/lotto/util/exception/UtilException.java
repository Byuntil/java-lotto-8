package lotto.util.exception;

public class UtilException extends IllegalArgumentException {
    private final UtilErrorMessage errorMessages;
    
    public UtilException(UtilErrorMessage message) {
        super(message.getValue());
        this.errorMessages = message;
    }
}
