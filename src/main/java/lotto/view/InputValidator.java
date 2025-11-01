package lotto.view;

import lotto.view.exception.InputErrorMessages;
import lotto.view.exception.InputException;

public final class InputValidator {
    private InputValidator() {
    }

    public static void validateBlankValue(final String value) {
        if (value == null || value.isBlank()) {
            throw new InputException(InputErrorMessages.BLANK_VALUE);
        }
    }
}
