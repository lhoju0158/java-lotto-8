package lotto.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.error.ErrorMessage;
import org.junit.jupiter.api.Test;

public class BonusNumberTest {

    @Test
    void 범위를_벗어나는_보너스_번호_입력() {
        // given
        String input = "47";

        // when, then
        assertThatThrownBy(() -> BonusNumber.of(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.OUT_OF_LOTTO_RANGE.getMessage());

    }
}
