package lotto.errror;

public enum ErrorMessage {
    DUPLICATE_LOTTO_NUM("로또 번호는 중복될 수 없습니다."),
    OVER_LOTTO_MAX("로또 번호는 6개여야 합니다."),
    OUT_OF_LOTTO_RANGE("로또 범위를 벗어납니다.");

    private static final String PREFIX = "[ERROR] ";
    private static final String SUFFIX = "\n 다시 입력해주세요.";
    private String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return PREFIX + message + SUFFIX;
    }
}
