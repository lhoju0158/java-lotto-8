package lotto.repository;

import lotto.entity.Lottos;
import lotto.vo.Amount;

public interface LottoRepository {

    void saveAmount(Amount amount);

    void saveLottos(Lottos lottos);

    Lottos findLottos();

    Amount getAmount();

}
