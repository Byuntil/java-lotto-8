package lotto.model;

import lotto.model.exception.ModelErrorMessage;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    private Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public static Lotto of(final List<Integer> numbers) {
        return new Lotto(numbers);
    }

    private void validate(List<Integer> numbers) {
        validateNumberCount(numbers);
        validateDuplicateNumber(numbers);
    }

    private void validateNumberCount(List<Integer> numbers) {
        if (numbers.size() != LottoFeature.NUMBER_COUNT) {
            throw new IllegalArgumentException(ModelErrorMessage.NUMBER_COUNT_EXCEEDED.getMessage());
        }
    }

    private void validateDuplicateNumber(List<Integer> numbers) {
        if (numbers.stream().distinct().count() != LottoFeature.NUMBER_COUNT) {
            throw new IllegalArgumentException(ModelErrorMessage.NUMBER_DUPLICATED.getMessage());
        }
    }

    @Override
    public String toString() {
        return String.join(", ", numbers.toString());
    }
}
