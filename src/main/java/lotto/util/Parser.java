package lotto.util;

import lotto.util.exception.UtilErrorMessage;

public class Parser {
    public Integer parseStringToInteger(final String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(UtilErrorMessage.NOT_NUMBER.getMessage());
        }
    }
}
