package lotto.serivce.internal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.vo.LottoCount;
import lotto.dto.request.Amount;
import lotto.errror.ErrorMessage;
import lotto.service.internal.Translator;
import org.junit.jupiter.api.Test;

public class TranslatorTest {
    private Translator translator = new Translator();
    private static final int UNIT = 1000;
    private static final int MAX_COUNT = 2000000;

    @Test
    public void Amount에서_LottoCount로_변환() {
        // given
        Amount amount = new Amount("1000");

        // when
        LottoCount lottoCount = translator.traslateAmountToLottoCount(amount);

        // then
        assertThat(lottoCount.getCount()).isEqualTo(1);
    }

    @Test
    public void 숫자가_아닌_입력() {
        // given
        Amount amount = new Amount("천원");

        // when, then
        assertThatThrownBy(() -> translator.traslateAmountToLottoCount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_AMOUNT_NOT_INT.getMessage());
    }

    @Test
    public void 나누어_떨어지지_않은_입력() {
        // given
        Amount amount = new Amount("1500");

        // when, then
        assertThatThrownBy(() -> translator.traslateAmountToLottoCount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_AMOUNT_UNIT.getMessage(Integer.toString(UNIT)));
    }

    @Test
    public void 최소_금액을_못넘기는_입력() {
        // given
        Amount amount = new Amount("500");

        // when, then
        assertThatThrownBy(() -> translator.traslateAmountToLottoCount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_AMOUNT_NOT_ENOUGH.getMessage(Integer.toString(UNIT)));
    }

    @Test
    public void 최대_개수를_초과하는_입력() {
        // given
        Amount amount = new Amount("2000001000");

        // when, then
        assertThatThrownBy(() -> translator.traslateAmountToLottoCount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_AMOUNT_OVER_RANGE.getMessage(Integer.toString(MAX_COUNT)));
    }

}
