package lotto.domain;

import java.util.List;
import lotto.entity.Lotto;
import lotto.error.ErrorMessage;

public class UserLotto extends Lotto {
    private static final int LOTTO_MIN = 1;
    private static final int LOTTO_MAX = 45;

    public UserLotto(List<Integer> numbers) {
        super(numbers);
        validate(numbers);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.stream()
                .anyMatch(number -> number < LOTTO_MIN || number > LOTTO_MAX)) {
            throw new IllegalArgumentException(ErrorMessage.OUT_OF_LOTTO_RANGE.getMessage());
        }
    }
}
