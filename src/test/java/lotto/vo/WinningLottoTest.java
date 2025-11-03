package lotto.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.error.ErrorMessage;
import org.junit.jupiter.api.Test;

public class WinningLottoTest {
    @Test
    public void 옳은_입력() {
        // given
        String numberInput = "1,2,3,4,5,6";
        String bonusInput = "7";

        // when
        WinningLotto winningLotto = WinningLotto.of(numberInput, bonusInput);

        // then
        assertThat(winningLotto.getNumbers()).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
    }

    @Test
    public void 숫자와_쉼표를_제외한_당첨_번호_입력() {
        // given
        String numberInput = "1.2.3.4.5.6";
        String bonusInput = "7";
        String divider = ",";

        // when, then
        assertThatThrownBy(() -> WinningLotto.of(numberInput, bonusInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_USER_NUMBERS.getMessage(divider));
    }

    @Test
    public void 문자열을_포함한_보너스_입력() {
        // given
        String numberInput = "1,2,3,4,5,6";
        String bonusInput = "일곱";

        // when, then
        assertThatThrownBy(() -> WinningLotto.of(numberInput, bonusInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_BONUS_NUMBER.getMessage());
    }

    @Test
    public void 띄어쓰기를_포함한_당첨_번호_입력() {
        // given
        String numberInput = "1, 2, 3, 4, 5, 6";
        String bonusInput = "7";

        // when
        WinningLotto winningLotto = WinningLotto.of(numberInput, bonusInput);

        // then
        assertThat(winningLotto.getNumbers()).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
    }

    @Test
    void 범위를_벗어나는_당첨_번호_입력() {
        // given
        String numberInput = "46,47,48,49,50,51";
        String bonusInput = "52";

        // when, then
        assertThatThrownBy(() -> WinningLotto.of(numberInput, bonusInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.OUT_OF_LOTTO_RANGE.getMessage());

    }


    @Test
    public void 당첨번호에_포함되는_보너스_번호() {
        // given
        String numberInput = "1,2,3,4,5,6";
        String bonusInput = "6";

        // when, then
        assertThatThrownBy(() -> WinningLotto.of(numberInput, bonusInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_WINNING_LOTTO.getMessage("6"));

    }
}
