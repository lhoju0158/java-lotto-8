package lotto.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.error.ErrorMessage;
import org.junit.jupiter.api.Test;

public class BonusNumberTest {

    @Test
    public void 옳은_입력() {
        // given
        String bonusInput = "7";

        // when
        BonusNumber bonusNumber = BonusNumber.of(bonusInput);

        // then
        assertThat(bonusNumber.getNumber()).isEqualTo(7);
    }

    @Test
    void 범위를_벗어나는_보너스_번호_입력() {
        // given
        String bonusInput = "47";

        // when, then
        assertThatThrownBy(() -> BonusNumber.of(bonusInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.OUT_OF_LOTTO_RANGE.getMessage());

    }

    @Test
    public void 문자열을_포함한_보너스_입력() {
        // given
        String bonusInput = "일곱";

        // when, then
        assertThatThrownBy(() -> BonusNumber.of(bonusInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_BONUS_NUMBER.getMessage());
    }
}
