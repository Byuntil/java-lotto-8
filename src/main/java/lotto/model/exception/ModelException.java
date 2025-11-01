package lotto.model.exception;

public class ModelException extends IllegalArgumentException {
    private final ModelErrorMessage errorMessages;

    public ModelException(ModelErrorMessage message) {
        super(message.getValue());
        this.errorMessages = message;
    }
}
