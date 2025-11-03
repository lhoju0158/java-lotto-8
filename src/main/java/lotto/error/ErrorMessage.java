package lotto.error;

public enum ErrorMessage {
    // 구입금액 입력
    INVALID_AMOUNT_UNIT("구입 금액은 %s로 나누어 떨어져야 합니다."),
    INVALID_AMOUNT_NOT_INT("구입 금액은 숫자입니다. "),
    INVALID_AMOUNT_NOT_ENOUGH("구입 금액은 최소 %s를 넘겨야 합니다."),
    INVALID_AMOUNT_OVER_RANGE("%s개 초과의 로또를 구매할 수 없습니다."),

    // 당첨 번호 입력
    DUPLICATE_LOTTO_NUM("로또 번호는 중복될 수 없습니다."),
    OVER_LOTTO_MAX("로또 번호는 6개여야 합니다."),
    OUT_OF_LOTTO_RANGE("로또 범위를 벗어납니다."),
    INVALID_USER_NUMBERS("당첨 번호와 %s외의 다른 입력은 할 수 없습니다."),

    // 보너스 번호 입력
    INVALID_BONUS_NUMBER("보너스 번호는 1개의 정수를 입력해야합니다."),
    INVALID_WINNING_LOTTO("%s는 이미 당첨 번호에 포함되어있습니다."),

    // 시스템 적 오류
    NOT_FOUND_LOTTOS("저장된 로또가 없습니다. 우선 저장하십시오,"),
    INVALID_AMOUNT("금액이 유효하지 않습니다.");

    private static final String PREFIX = "[ERROR] ";
    private String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return PREFIX + message;
    }

    public String getMessage(String s) {
        return PREFIX + String.format(message, s);
    }
}
