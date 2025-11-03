package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.controller.LottoController;
import lotto.repository.CustomLottoRepository;
import lotto.service.LottoService;
import lotto.service.internal.CustomLottoPurchaser;

public class Application {
    public static void main(String[] args) {
        try {
            LottoController lottoController = LottoController.of(
                    LottoService.of(new CustomLottoPurchaser(), new CustomLottoRepository()));
            lottoController.run();
        } finally {
            Console.close();
        }

    }
}
