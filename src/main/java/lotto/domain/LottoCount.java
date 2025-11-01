package lotto.domain;

import lotto.errror.ErrorMessage;

public class LottoCount {
    private static final int UNIT = 1000;
    private int number;

    LottoCount(int number) {
        validate(number);
        this.number = number;
    }

    private void validate(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_AMOUNT_NOT_ENOUGH.getMessage(Integer.toString(UNIT)));
        }
        if (number % UNIT != 0) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_AMOUNT_NOT_INT.getMessage(Integer.toString(UNIT)));
        }
    }
}
