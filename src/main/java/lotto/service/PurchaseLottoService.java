package lotto.service;

import lotto.dto.request.Amount;
import lotto.service.internal.Translator;
import lotto.vo.Lotto;
import lotto.vo.LottoCount;

public class GenerateLottoService {
    private final Translator translator;

    private GenerateLottoService(Translator translator) {
        this.translator = translator;
    }

    public static GenerateLottoService of(Translator translator) {
        return new GenerateLottoService(translator);
    }

    public void generate(Amount amount) {
        LottoCount lottoCount = translator.traslateAmountToLottoCount(amount);

    }
}
