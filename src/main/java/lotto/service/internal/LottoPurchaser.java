package lotto.service.internal;

import lotto.vo.LottoCount;
import lotto.entity.Lottos;

public interface LottoPurchaser {
    Lottos purchase(LottoCount lottoCount);
}
