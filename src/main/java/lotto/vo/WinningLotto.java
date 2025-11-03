package lotto.vo;

import java.util.List;
import lotto.entity.Lotto;
import lotto.error.ErrorMessage;

public class WinningLotto extends Lotto {
    private static final int LOTTO_MIN = 1;
    private static final int LOTTO_MAX = 45;
    private static final String DIVIDER = ",";
    private final BonusNumber bonusNumber;


    private WinningLotto(List<Integer> numbers, BonusNumber bonusNumber) {
        super(numbers);
        this.bonusNumber = bonusNumber;

    }

    public static WinningLotto of(String numbersInput, String bonusNumberInput) {
        List<Integer> numbers = validateNumbers(numbersInput);
        BonusNumber bonusNumber = BonusNumber.of(bonusNumberInput);
        validateRedundancy(numbers, bonusNumber);
        return new WinningLotto(numbers, bonusNumber);
    }

    private static List<Integer> validateNumbers(String numbersInput) {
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

    private static void validateRedundancy(List<Integer> numbers, BonusNumber bonusNumber) {
        if (numbers.contains(bonusNumber.getNumber())) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_WINNING_LOTTO
                            .getMessage(Integer.toString(bonusNumber.getNumber())));
        }
    }

    public BonusNumber getBonusNumber() {
        return bonusNumber;
    }

}
