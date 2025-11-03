package lotto.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.error.ErrorMessage;
import org.junit.jupiter.api.Test;

public class WinningLottoTest {

    @Test
    public void 당첨번호에_포함되는_보너스_번호() {
        // given
        WinningNumber winningNumber = WinningNumber.of("1,2,3,4,5,6");
        BonusNumber bonusNumber = BonusNumber.of("6");

        // when, then
        assertThatThrownBy(() -> new WinningLotto(winningNumber, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_WINNING_LOTTO.getMessage("6"));

    }
}
