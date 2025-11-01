package lotto.util.exception;

public enum UtilErrorMessage {
    NOT_NUMBER("[ERROR] 숫자가 아닌 값은 입력할 수 없습니다."),
    ;

    private final String value;

    UtilErrorMessage(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
