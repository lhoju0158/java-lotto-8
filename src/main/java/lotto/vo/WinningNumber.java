package lotto.vo;

import java.util.List;
import lotto.entity.Lotto;
import lotto.error.ErrorMessage;

public class WinningNumber extends Lotto {
    private static final int LOTTO_MIN = 1;
    private static final int LOTTO_MAX = 45;
    private static final String DIVIDER = ",";

    private WinningNumber(List<Integer> numbers) {
        super(numbers);
    }

    public static WinningNumber of(String numbersInput) {
        List<Integer> numbers = validate(numbersInput);
        return new WinningNumber(numbers);
    }

    private static List<Integer> validate(String numbersInput) {
        List<String> inputNumbers = List.of(numbersInput.split(DIVIDER));
        List<Integer> resultNumbers;
        try {
            resultNumbers = inputNumbers.stream()
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_USER_NUMBERS.getMessage(DIVIDER));
        }
        if (resultNumbers.stream()
                .anyMatch(number -> number < LOTTO_MIN || number > LOTTO_MAX)) {
            throw new IllegalArgumentException(ErrorMessage.OUT_OF_LOTTO_RANGE.getMessage());
        }
        return resultNumbers;
    }
}
