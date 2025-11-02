package lotto.repository;

import lotto.entity.Lottos;
import lotto.error.ErrorMessage;

public class CustomLottosRepository implements LottosRepository {
    private Lottos lottos;

    @Override
    public void saveLottos(Lottos lottos) {
        this.lottos = lottos;
    }

    @Override
    public Lottos findLottos() {
        if (lottos == null) {
            throw new RuntimeException(ErrorMessage.NOT_FOUND_LOTTOS.getMessage());
        }
        return lottos;
    }

}
