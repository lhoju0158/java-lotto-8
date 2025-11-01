package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.errror.ErrorMessage;
import org.junit.jupiter.api.Test;

public class LottoCountTest {
    private static final int UNIT = 1000;
    private static final int MAX_COUNT = 2000000;

    @Test
    public void 나누어_떨어지지_않은_입력() {
        // given
        int amount = 1500;

        // when, then
        assertThatThrownBy(() -> new LottoCount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_AMOUNT_UNIT.getMessage(Integer.toString(UNIT)));
    }

    @Test
    public void 최소_금액을_못넘기는_입력() {
        // given
        int amount = 500;

        // when, then
        assertThatThrownBy(() -> new LottoCount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_AMOUNT_NOT_ENOUGH.getMessage(Integer.toString(UNIT)));
    }

    @Test
    public void 최대_개수를_초과하는_입력() {
        // given
        int amount = 2000001000;

        // when, then
        assertThatThrownBy(() -> new LottoCount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_AMOUNT_OVER_RANGE.getMessage(Integer.toString(MAX_COUNT)));
    }
}
