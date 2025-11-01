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


}
