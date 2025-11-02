package lotto.entity;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.vo.Rank;
import lotto.vo.WinningLotto;

public class Lottos {
    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    public Map<Rank, Integer> calculateStatistics(WinningLotto winningLotto) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            result.put(rank, 0);
        }
        for (Lotto lotto : this.lottos) {
            Rank rank = getRank(lotto, winningLotto);
            result.put(rank, result.get(rank) + 1);
        }
        return result;
    }

    private Rank getRank(Lotto lotto, WinningLotto winningLotto) {
        List<Integer> winningLottoNumbers = winningLotto.getUserLotto().getNumbers();
        int count = (int) lotto.getNumbers().stream()
                .filter(winningLottoNumbers::contains)
                .count();
        boolean bonusMatch = lotto.getNumbers().contains(winningLotto.getBonusNumber().getNumber());

        return Rank.getRank(count, bonusMatch);
    }
}
