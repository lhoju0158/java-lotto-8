package lotto.service.internal;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.entity.Lotto;
import lotto.vo.Amount;
import lotto.entity.Lottos;

public class CustomLottoPurchaser implements LottoPurchaser {
    private static final int START = 1;
    private static final int END = 45;
    private static final int SIZE = 6;

    @Override
    public Lottos purchase(Amount amount) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < amount.getCount(); i++) {
            lottos.add(new Lotto(getRandomNumbers()));
        }
        return new Lottos(lottos);
    }

    private List<Integer> getRandomNumbers() {
        return Randoms.pickUniqueNumbersInRange(START, END, SIZE);
    }
}
