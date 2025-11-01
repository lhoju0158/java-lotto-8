package lotto.errror;

public enum ErrorMessage {
    DUPLICATE_LOTTO_NUM("로또 번호는 중복될 수 없습니다."),
    OVER_LOTTO_MAX("로또 번호는 6개여야 합니다."),
    OUT_OF_LOTTO_RANGE("로또 범위를 벗어납니다."),
    INVALID_AMOUNT_UNIT("구입 금액은 %s로 나누어 떨어져야 합니다."),
    INVALID_AMOUNT_NOT_INT("구입 금액은 숫자입니다. "),
    INVALID_AMOUNT_NOT_ENOUGH("구입 금액은 최소 %s를 넘겨야 합니다."),
    INVALID_AMOUNT_OVER_RANGE("%s개 초과의 로또를 구매할 수 없습니다.");

    private static final String PREFIX = "[ERROR] ";
    private static final String SUFFIX = "\n 다시 입력해주세요.";
    private String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return PREFIX + message + SUFFIX;
    }

    public String getMessage(String s) {
        return PREFIX + String.format(message, s) + SUFFIX;
    }
}
