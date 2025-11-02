package lotto.service;

import java.util.Map;
import lotto.dto.request.Amount;
import lotto.dto.response.PurchaseResult;
import lotto.dto.request.WinningAndBonus;
import lotto.dto.response.StatisticsResults;
import lotto.repository.CustomLottoRepository;
import lotto.repository.LottoRepository;
import lotto.service.internal.LottoPurchaser;
import lotto.service.internal.StatisticsGenerator;
import lotto.service.internal.Translator;
import lotto.vo.LottoCount;
import lotto.entity.Lottos;
import lotto.vo.Rank;
import lotto.vo.WinningLotto;

public class LottoService {
    private final LottoPurchaser lottoPurchaser;
    private final LottoRepository lottoRepository;

    private LottoService(LottoPurchaser lottoPurchaser) {
        this.lottoPurchaser = lottoPurchaser;
        lottoRepository = new CustomLottoRepository();
    }

    public static LottoService of(LottoPurchaser lottoPurchaser) {
        return new LottoService(lottoPurchaser);
    }

    public PurchaseResult purchase(Amount amount) {
        LottoCount lottoCount = Translator.translateToLottoCount(amount);
        Lottos lottos = lottoPurchaser.purchase(lottoCount);
        lottoRepository.saveLottos(lottos);
        lottoRepository.saveAmount(Integer.parseInt(amount.amount()));
        return Translator.translateToPurchasedLottos(lottoCount, lottos);
    }

    public StatisticsResults calculate(WinningAndBonus winningAndBonus) {
        WinningLotto winningLotto = Translator.translateToWinningLotto(winningAndBonus);
        Map<Rank, Integer> statisticsResult = lottoRepository.findLottos().calculateStatistics(winningLotto);
        float earningRate = StatisticsGenerator.calculateEarningRate(statisticsResult, lottoRepository.getAmount());
        return Translator.translateToStatisticsResult(statisticsResult, earningRate);
    }
}
