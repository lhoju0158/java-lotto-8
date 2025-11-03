package lotto.serivce.internal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.dto.response.PurchaseResult;
import lotto.dto.response.PurchasedLotto;
import lotto.dto.response.StatisticResult;
import lotto.entity.Lotto;
import lotto.vo.Amount;
import lotto.error.ErrorMessage;
import lotto.service.internal.Translator;
import lotto.entity.Lottos;
import lotto.vo.Rank;
import lotto.vo.WinningLotto;
import org.junit.jupiter.api.Test;

public class TranslatorTest {


    @Test
    public void LottoCount와_Lottos에서_PurchaseResult로_변환() {
        // given
        Amount amount = Amount.of("1000");
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lottos lottos = new Lottos(List.of(lotto));

        // when
        PurchaseResult purchaseResult = Translator.translateToPurchasedLottos(amount, lottos);

        // then
        assertThat(purchaseResult.count()).isEqualTo(1);
        assertThat(purchaseResult.purchasedLottos()).contains(new PurchasedLotto(List.of(1, 2, 3, 4, 5, 6)));
    }


    @Test
    public void 결과_출력_dto로_변환() {
        // given
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);
        Rank rank = Rank.FIFTH;
        for (Rank r : Rank.values()) {
            results.put(r, 0);
        }
        results.put(rank, results.get(rank) + 1);
        float earningRate = 60.0f;

        // when
        List<StatisticResult> statisticResults = Translator.translateToStatisticsResult(results, earningRate)
                .statisticResults();
        float earningRateResult = Translator.translateToStatisticsResult(results, earningRate).earningRate();

        // then
        assertThat(statisticResults.getFirst().lottoCount()).isEqualTo(1);
        assertThat(statisticResults.getFirst().bonusMatch()).isEqualTo(rank.isBonusMatch());
        assertThat(statisticResults.getFirst().prizeMoney()).isEqualTo(rank.getPrize());
        assertThat(statisticResults.getFirst().matchCount()).isEqualTo(rank.getMatchCount());
        assertThat(earningRateResult).isEqualTo(earningRate);
    }
}
