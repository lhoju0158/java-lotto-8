package lotto.controller;

import lotto.dto.response.PurchaseResult;
import lotto.dto.response.StatisticsResults;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final LottoService lottoService;

    private LottoController(LottoService lottoService) {
        this.lottoService = lottoService;
    }

    public static LottoController of(LottoService lottoService) {
        return new LottoController(lottoService);
    }

    public void run() {
        PurchaseResult purchaseResult = lottoService.purchase(InputView.readAmount());
        OutputView.printPurchaseResult(purchaseResult);
        StatisticsResults statisticsResults = lottoService.produceStatistics(InputView.readWinningLotto());
        OutputView.printStatisticsResult(statisticsResults);
    }
}
