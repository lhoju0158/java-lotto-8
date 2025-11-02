package lotto.repository;

import lotto.entity.Lottos;
import lotto.error.ErrorMessage;

public class CustomLottoRepository implements LottoRepository {
    private Lottos lottos;
    private int amount;

    @Override
    public void saveAmount(int amount) {
        this.amount = amount;
    }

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

    @Override
    public int getAmount() {
        return amount;
    }

}
