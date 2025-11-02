package lotto.service;

import lotto.dto.request.Amount;
import lotto.dto.response.PurchaseResult;
import lotto.dto.request.WinningAndBonus;
import lotto.repository.CustomLottoRepository;
import lotto.repository.LottoRepository;
import lotto.service.internal.LottoPurchaser;
import lotto.service.internal.Translator;
import lotto.vo.LottoCount;
import lotto.entity.Lottos;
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

    public void calculate(WinningAndBonus winningAndBonus, PurchaseResult purchaseResult) {
        WinningLotto winningLotto = Translator.translateToWinningLotto(winningAndBonus);
        lottoRepository.findLottos().calculateStatistics(winningLotto);

    }
}
