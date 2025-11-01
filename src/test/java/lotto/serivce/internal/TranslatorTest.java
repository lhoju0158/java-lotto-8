package lotto.serivce.internal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.dto.response.PurchaseResult;
import lotto.dto.response.PurchasedLotto;
import lotto.vo.Lotto;
import lotto.vo.LottoCount;
import lotto.dto.request.Amount;
import lotto.errror.ErrorMessage;
import lotto.service.internal.Translator;
import lotto.vo.Lottos;
import org.junit.jupiter.api.Test;

public class TranslatorTest {
    @Test
    public void Amount에서_LottoCount로_변환() {
        // given
        Amount amount = new Amount("1000");

        // when
        LottoCount lottoCount = Translator.translateToLottoCount(amount);

        // then
        assertThat(lottoCount.getCount()).isEqualTo(1);
    }

    @Test
    public void 숫자가_아닌_입력() {
        // given
        Amount amount = new Amount("천원");

        // when, then
        assertThatThrownBy(() -> Translator.translateToLottoCount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_AMOUNT_NOT_INT.getMessage());
    }

    @Test
    public void LottoCount와_Lottos에서_PurchaseResult로_변환() {
        // given
        LottoCount lottoCount = new LottoCount(1000);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lottos lottos = new Lottos(List.of(lotto));

        // when
        PurchaseResult purchaseResult = Translator.translateToPurchasedLottos(lottoCount, lottos);

        // then
        assertThat(purchaseResult.count()).isEqualTo(1);
        assertThat(purchaseResult.purchasedLottos()).contains(new PurchasedLotto(List.of(1, 2, 3, 4, 5, 6)));
    }


}
