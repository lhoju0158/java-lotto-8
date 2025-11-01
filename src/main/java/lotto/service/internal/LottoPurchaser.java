package lotto.service.internal;

import lotto.vo.LottoCount;
import lotto.vo.Lottos;

public interface LottoPurchaser {
    Lottos purchase(LottoCount lottoCount);
}
