package lotto.repository;

import lotto.entity.Lottos;
import lotto.error.ErrorMessage;
import lotto.vo.Amount;

public class CustomLottoRepository implements LottoRepository {
    private Lottos lottos;
    private Amount amount;

    @Override
    public void saveAmount(Amount amount) {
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
    public Amount getAmount() {
        return amount;
    }

}
