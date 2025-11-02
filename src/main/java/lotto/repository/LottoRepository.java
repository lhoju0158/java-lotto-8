package lotto.repository;

import lotto.entity.Lottos;

public interface LottoRepository {

    void saveAmount(int amount);

    void saveLottos(Lottos lottos);

    Lottos findLottos();

    int getAmount();


}
