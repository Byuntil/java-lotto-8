package lotto.model.exception;

import lotto.model.LottoFeature;

public enum ModelErrorMessage {
    NOT_POSITIVE_INTEGER("[ERROR] 양의 정수로만 입력해주세요."),
    NOT_DIVISIBLE_BY_LOTTO_PRICE("[ERROR] " + LottoFeature.PRICE + "단위의 금액을 입력해주세요.");

    private final String value;

    ModelErrorMessage(String message) {
        this.value = message;
    }

    public String getValue() {
        return value;
    }
}
