package lotto.domain;

import java.util.List;
import java.util.stream.Collectors;
import lotto.errror.ErrorMessage;

public class Lotto {
    private final List<Integer> numbers; // 접근 제어자 변경 불가, numbers 제외 추가 불가

    private Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public static Lotto of(List<Integer> numbers) {
        return new Lotto(numbers);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.OVER_LOTTO_MAX.getMessage());
        }
        if (numbers.size() != numbers.stream().distinct().count()) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_LOTTO_NUM.getMessage());
        }
    }

    public List<Integer> getNumbers() {
        return numbers.stream()
                .collect(Collectors.toUnmodifiableList());
    }

}
