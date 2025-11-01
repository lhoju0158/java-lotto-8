package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class Lottos {
    private List<Lotto> lottos;

    public Lottos(LottoCount lottoCount) {
        lottos = new ArrayList<Lotto>(lottoCount.getCount());
    }

    public void purchase() {

    }
}
