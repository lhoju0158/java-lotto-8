package lotto.repository;

import lotto.entity.Lottos;

public interface LottosRepository {
    void saveLottos(Lottos lottos);

    Lottos findLottos();

}
