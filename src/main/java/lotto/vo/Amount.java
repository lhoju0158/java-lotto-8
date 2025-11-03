package lotto.vo;

import lotto.error.ErrorMessage;

public class Amount {
    private static final int UNIT = 1000;
    private static final int MAX_COUNT = 2000000;
    private int amount;

    private Amount(int amount) {
        this.amount = amount;
    }

    public static Amount of(String amount) {
        return new Amount(validate(amount));
    }

    private static int validate(String amount) {
        int number;
        try {
            number = Integer.parseInt(amount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT_NOT_INT.getMessage());
        }
        if (number < UNIT) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_AMOUNT_NOT_ENOUGH.getMessage(Integer.toString(UNIT)));
        }
        if (number > MAX_COUNT * UNIT) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_AMOUNT_OVER_RANGE.getMessage(Integer.toString(MAX_COUNT)));

        }
        if (number % UNIT != 0) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_AMOUNT_UNIT.getMessage(Integer.toString(UNIT)));
        }
        return number;
    }

    public int getCount() {
        return amount / UNIT;
    }

    public int getAmount() {
        return amount;
    }
}
