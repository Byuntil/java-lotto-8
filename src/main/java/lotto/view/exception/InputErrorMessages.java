package lotto.view.exception;

public enum InputErrorMessages {
    BLANK_VALUE("[ERROR] 빈 값은 입력할 수 없습니다.");

    private final String value;

    InputErrorMessages(String message) {
        this.value = message;
    }

    public String getValue() {
        return value;
    }
}
