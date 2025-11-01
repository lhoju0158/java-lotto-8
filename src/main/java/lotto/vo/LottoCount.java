package lotto.vo;

import lotto.errror.ErrorMessage;

public class LottoCount {
    private static final int UNIT = 1000;
    private static final int MAX_COUNT = 2000000;
    private int count;

    public LottoCount(int amount) {
        validate(amount);
        this.count = divide(amount);
    }

    private void validate(int amount) {
        if (amount < UNIT) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_AMOUNT_NOT_ENOUGH.getMessage(Integer.toString(UNIT)));
        }
        if (amount > MAX_COUNT * UNIT) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_AMOUNT_OVER_RANGE.getMessage(Integer.toString(MAX_COUNT)));

        }
        if (amount % UNIT != 0) {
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
