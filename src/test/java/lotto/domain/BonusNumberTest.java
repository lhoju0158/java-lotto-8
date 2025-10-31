package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.errror.ErrorMessage;
import org.junit.jupiter.api.Test;

public class BonusNumberTest {

    @Test
    void 범위를_벗어나는_보너스_번호_입력() {
        // given
        int input = 47;

        // when, then
        assertThatThrownBy(() -> new BonusNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.OUT_OF_LOTTO_RANGE.getMessage());

    }
}
