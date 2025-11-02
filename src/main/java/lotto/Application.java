package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoService;
import lotto.service.internal.CustomLottoPurchaser;

public class Application {
    public static void main(String[] args) {
        LottoController lottoController
                = LottoController.of(LottoService.of(new CustomLottoPurchaser()));
        lottoController.run();
    }
}
