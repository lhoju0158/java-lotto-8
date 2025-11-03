package lotto.service.internal;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lotto.dto.response.PurchaseResult;
import lotto.dto.response.PurchasedLotto;
import lotto.dto.response.StatisticsResult;
import lotto.dto.response.StatisticsResults;
import lotto.vo.Amount;
import lotto.entity.Lottos;
import lotto.vo.Rank;

public final class Translator {

    private Translator() {
    }

    public static PurchaseResult translateToPurchasedLottos(Amount amount, Lottos lottos) {
        List<PurchasedLotto> purchasedLottos = lottos.getLottos().stream()
                .map(lotto -> new PurchasedLotto(lotto.getNumbers()))
                .toList();
        return new PurchaseResult(amount.getCount(), purchasedLottos);
    }

    public static StatisticsResults translateToStatisticsResult(Map<Rank, Integer> results, float earningRate) {
        List<StatisticsResult> singleResults = Stream.of(Rank.values())
                .filter(rank -> rank != Rank.NOTHING)
                .sorted(Comparator.comparingInt(Rank::getPrize))
                .map(rank -> new StatisticsResult(
                        rank.getMatchCount(),
                        rank.isBonusMatch(),
                        rank.getPrize(),
                        results.get(rank)
                ))
                .collect(Collectors.toList());

        return new StatisticsResults(singleResults, earningRate);
    }
}
