package lotto.service.internal;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.entity.Lotto;
import lotto.vo.LottoCount;
import lotto.entity.Lottos;

public class CustomLottoPurchaser implements LottoPurchaser {
    private static final int START = 1;
    private static final int END = 45;
    private static final int SIZE = 6;

    @Override
    public Lottos purchase(LottoCount lottoCount) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < lottoCount.getCount(); i++) {
            lottos.add(new Lotto(Randoms.pickUniqueNumbersInRange(START, END, SIZE)));
        }
        return new Lottos(lottos);
    }
}
