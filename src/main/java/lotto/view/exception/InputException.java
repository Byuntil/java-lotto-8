package lotto.view.exception;

public class InputException extends IllegalArgumentException {
    private final InputErrorMessages errorMessages;

    public InputException(InputErrorMessages message) {
        super(message.getValue());
        this.errorMessages = message;
    }
}
