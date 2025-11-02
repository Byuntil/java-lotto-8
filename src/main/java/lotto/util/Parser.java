package lotto.util;

import lotto.util.exception.UtilErrorMessage;

import java.util.List;

public class Parser {
    public Integer parseStringToInteger(final String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(UtilErrorMessage.NOT_NUMBER.getMessage());
        }
    }

    public List<Integer> parseWinningLottoNumber(final String rawLottoWinningNumber) {
        return Splitter.split(rawLottoWinningNumber).stream()
                .map(this::parseStringToInteger)
                .toList();
    }
}
