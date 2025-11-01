package lotto.domain;

import lotto.errror.ErrorMessage;

public class LottoCount {
    private static final int UNIT = 1000;
    private int count;

    public LottoCount(int count) {
        validate(count);
        this.count = divide(count);
    }

    private void validate(int count) {
        if (count < UNIT) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_AMOUNT_NOT_ENOUGH.getMessage(Integer.toString(UNIT)));
        }
        if (count % UNIT != 0) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_AMOUNT_UNIT.getMessage(Integer.toString(UNIT)));
        }
    }

    private int divide(int count) {
        return count / UNIT;
    }

    public int getCount() {
        return count;
    }
}
