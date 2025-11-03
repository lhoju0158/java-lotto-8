package lotto.service.internal;

import lotto.vo.Amount;
import lotto.entity.Lottos;

public interface LottoPurchaser {
    Lottos purchase(Amount amount);
}
