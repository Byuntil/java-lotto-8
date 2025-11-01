package lotto.model;

import lotto.model.exception.ModelErrorMessage;
import lotto.model.exception.ModelException;

public record PurchaseAmount(int purchaseAmount) {

    public PurchaseAmount {
        validate(purchaseAmount);
    }

    public static PurchaseAmount of(final int price) {
        return new PurchaseAmount(price);
    }

    public int calculateLottoAmount() {
        return purchaseAmount / LottoFeature.PRICE;
    }

    private void validate(final int amount) {
        validatePositive(amount);
        validateUnit(amount);
    }

    private void validatePositive(final int amount) {
        if (amount <= 0)
            throw new ModelException(ModelErrorMessage.NOT_POSITIVE_INTEGER);

    }

    private void validateUnit(final int amount) {
        if (amount % LottoFeature.PRICE != 0)
            throw new ModelException(ModelErrorMessage.NOT_DIVISIBLE_BY_LOTTO_PRICE);
    }
}
