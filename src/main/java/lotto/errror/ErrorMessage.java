package lotto.errror;

public enum ErrorMessage {
    DUPLICATE_LOTTO_NUM("로또 "),
    OVER_LOTTO_MAX("로또 번호는 6개여야 합니다.");

    private static final String PREFIX = "[ERROR] ";
    private String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return PREFIX + message;
    }
}
