package lotto.service;

import lotto.dto.request.Amount;
import lotto.dto.response.PurchaseResult;
import lotto.service.internal.LottoPurchaser;
import lotto.service.internal.Translator;
import lotto.vo.LottoCount;
import lotto.vo.Lottos;

public class PurchaseLottoService {
    private final LottoPurchaser lottoPurchaser;

    private PurchaseLottoService(LottoPurchaser lottoPurchaser) {
        this.lottoPurchaser = lottoPurchaser;
    }

    public static PurchaseLottoService of(LottoPurchaser lottoPurchaser) {
        return new PurchaseLottoService(lottoPurchaser);
    }

    public PurchaseResult purchase(Amount amount) {
        LottoCount lottoCount = Translator.translateToLottoCount(amount);
        Lottos lottos = lottoPurchaser.purchase(lottoCount);
        return Translator.translateToPurchasedLottos(lottoCount, lottos);
    }
}
