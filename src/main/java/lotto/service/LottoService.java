package lotto.service;

import java.util.Map;
import lotto.dto.response.PurchaseResult;
import lotto.dto.response.StatisticsResults;
import lotto.repository.LottoRepository;
import lotto.service.internal.LottoPurchaser;
import lotto.service.internal.Translator;
import lotto.vo.Amount;
import lotto.entity.Lottos;
import lotto.vo.Rank;
import lotto.vo.Statistics;
import lotto.vo.WinningLotto;

public class LottoService {
    private final LottoPurchaser lottoPurchaser;
    private final LottoRepository lottoRepository;

    private LottoService(LottoPurchaser lottoPurchaser, LottoRepository lottoRepository) {
        this.lottoPurchaser = lottoPurchaser;
        this.lottoRepository = lottoRepository;
    }

    public static LottoService of(LottoPurchaser lottoPurchaser, LottoRepository lottoRepository) {
        return new LottoService(lottoPurchaser, lottoRepository);
    }

    public PurchaseResult purchase(Amount amount) {
        Lottos lottos = lottoPurchaser.purchase(amount);
        saveData(lottos, amount);
        return Translator.translateToPurchasedLottos(amount, lottos);
    }

    public StatisticsResults produceStatistics(WinningLotto winningLotto) {
        Map<Rank, Integer> statisticsResult = lottoRepository.findLottos().calculateStatistics(winningLotto);
        Amount amount = lottoRepository.getAmount();

        Statistics statistics = new Statistics(statisticsResult);
        float earningRate = statistics.calculateEarningRate(amount);

        return Translator.translateToStatisticsResult(statisticsResult, earningRate);
    }

    private void saveData(Lottos lottos, Amount amount) {
        lottoRepository.saveLottos(lottos);
        lottoRepository.saveAmount(amount);
    }
}
