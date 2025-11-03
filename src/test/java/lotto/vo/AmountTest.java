package lotto.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.error.ErrorMessage;
import lotto.service.internal.Translator;
import org.junit.jupiter.api.Test;

public class AmountTest {
    private static final int UNIT = 1000;
    private static final int MAX_COUNT = 2000000;

    @Test
    public void Amount에서_Count_얻어오기() {
        // given
        Amount amount = Amount.of("1000");

        // when
        int count = amount.getCount();

        // then
        assertThat(count).isEqualTo(1);
    }

    @Test
    public void 숫자가_아닌_입력() {
        // given
        String amount = "천원";

        // when, then
        assertThatThrownBy(() -> Amount.of(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_AMOUNT_NOT_INT.getMessage());
    }

    @Test
    public void 나누어_떨어지지_않은_입력() {
        // given
        String amount = "1500";

        // when, then
        assertThatThrownBy(() -> Amount.of(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_AMOUNT_UNIT.getMessage(Integer.toString(UNIT)));
    }

    @Test
    public void 최소_금액을_못넘기는_입력() {
        // given
        String amount = "500";

        // when, then
        assertThatThrownBy(() -> Amount.of(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_AMOUNT_NOT_ENOUGH.getMessage(Integer.toString(UNIT)));
    }

    @Test
    public void 최대_개수를_초과하는_입력() {
        // given
        String amount = "2000001000";

        // when, then
        assertThatThrownBy(() -> Amount.of(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_AMOUNT_OVER_RANGE.getMessage(Integer.toString(MAX_COUNT)));
    }
}
