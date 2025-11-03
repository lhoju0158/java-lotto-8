package lotto.vo;

import lotto.error.ErrorMessage;

public class Amount {
    private static final int UNIT = 1000;
    private static final int MAX_COUNT = 2000000;
    private int amount;

    private Amount(int amount) {
        this.amount = amount;
    }

    public static Amount of(String amountInput) {
        return new Amount(validate(amountInput));
    }

    private static int validate(String amountInput) {
        int number = parseAmount(amountInput);
        validateAmountRules(number);
        return number;
    }

    private static int parseAmount(String amountInput) {
        try {
            return Integer.parseInt(amountInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT_NOT_INT.getMessage());
        }
    }

    private static void validateAmountRules(int number) {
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
    }

    public int getCount() {
        return amount / UNIT;
    }

    public int getAmount() {
        return amount;
    }
}