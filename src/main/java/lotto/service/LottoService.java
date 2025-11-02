package lotto.service;

import lotto.model.Lotto;
import lotto.model.PurchaseAmount;
import lotto.util.RandomNumberPicker;

import java.util.List;
import java.util.stream.IntStream;

public class LottoService {
    public List<Lotto> issueTickets(final PurchaseAmount purchaseAmount) {
        return IntStream.range(0, purchaseAmount.calculateLottoAmount())
                .mapToObj(i -> Lotto.of(pickRandomSortedNumbers()))
                .toList();
    }

    private List<Integer> pickRandomSortedNumbers() {
        List<Integer> numbers = RandomNumberPicker.pickRandomNumberInRange();
        numbers.sort(Integer::compareTo);
        return numbers;
    }
}
