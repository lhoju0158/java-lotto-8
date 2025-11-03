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
        return new WinningNumber(validate(numbersInput));
    }

    private static List<Integer> validate(String numbersInput) {
        List<Integer> resultNumbers = parseNumbers(numbersInput);
        validateRange(resultNumbers);
        return resultNumbers;
    }


    private static List<Integer> parseNumbers(String numbersInput) {
        List<String> inputNumbers = List.of(numbersInput.split(DIVIDER));
        try {
            return inputNumbers.stream()
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_USER_NUMBERS.getMessage(DIVIDER));
        }
    }
    
    private static void validateRange(List<Integer> numbers) {
        if (numbers.stream()
                .anyMatch(number -> number < LOTTO_MIN || number > LOTTO_MAX)) {
            throw new IllegalArgumentException(ErrorMessage.OUT_OF_LOTTO_RANGE.getMessage());
        }
    }
}