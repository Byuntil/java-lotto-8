package lotto.util;

import lotto.util.exception.UtilErrorMessage;
import lotto.util.exception.UtilException;

public class Parser {
    public Integer parseStringToInteger(final String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new UtilException(UtilErrorMessage.NOT_NUMBER);
        }
    }
}
