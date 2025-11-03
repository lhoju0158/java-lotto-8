package lotto.vo;

import lotto.error.ErrorMessage;

public class BonusNumber {
    private static final int LOTTO_MIN = 1;
    private static final int LOTTO_MAX = 45;
    private final int number;

    private BonusNumber(int number) {
        this.number = number;
    }

    public static BonusNumber of(String input) {
        return new BonusNumber(validate(input));
    }

    private static int validate(String input) {
        int result;
        try {
            result = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_BONUS_NUMBER.getMessage());
        }
        if (result < LOTTO_MIN || result > LOTTO_MAX) {
            throw new IllegalArgumentException(ErrorMessage.OUT_OF_LOTTO_RANGE.getMessage());
        }
        return result;
    }

    public int getNumber() {
        return number;
    }

}
