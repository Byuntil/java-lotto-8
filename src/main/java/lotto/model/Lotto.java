package lotto.model;

import lotto.model.validator.LottoNumberValidator;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    private Lotto(List<Integer> numbers) {
        LottoNumberValidator.validateNumber(numbers);
        this.numbers = List.copyOf(numbers);
    }

    public static Lotto of(final List<Integer> numbers) {
        return new Lotto(numbers);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public boolean contains(final int number) {
        return numbers.contains(number);
    }

    public int getMatchedCount(final List<Integer> userNumbers) {
        return Math.toIntExact(userNumbers.stream()
                .filter(this::contains)
                .count());
    }
}
