package lotto.entity;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import lotto.vo.BonusNumber;
import lotto.vo.Rank;
import lotto.vo.UserLotto;
import lotto.vo.WinningLotto;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class LottosTest {
    private static WinningLotto winningLotto;

    @BeforeAll
    public static void setUp() {
        UserLotto winningNumbers = new UserLotto(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        winningLotto = new WinningLotto(winningNumbers, bonusNumber);
    }

    @Test
    public void 모든_등수가_포함된_당첨_통계() {
        // given
        // 1등 1개, 2등 1개, 3등 1개, 4등 1개, 5등 1개, 꽝 2개
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), // 1등 (6개 일치)
                new Lotto(List.of(1, 2, 3, 4, 5, 7)), // 2등 (5개 + 보너스)
                new Lotto(List.of(1, 2, 3, 4, 5, 8)), // 3등 (5개)
                new Lotto(List.of(1, 2, 3, 4, 8, 9)), // 4등 (4개)
                new Lotto(List.of(1, 2, 3, 8, 9, 10)), // 5등 (3개)
                new Lotto(List.of(1, 2, 8, 9, 10, 11)), // 꽝 (2개)
                new Lotto(List.of(8, 9, 10, 11, 12, 13)) // 꽝 (0개)
        ));

        // when
        Map<Rank, Integer> statistics = lottos.calculateStatistics(winningLotto);

        // when
        assertThat(statistics)
                .containsEntry(Rank.FIRST, 1)
                .containsEntry(Rank.SECOND, 1)
                .containsEntry(Rank.THIRD, 1)
                .containsEntry(Rank.FOURTH, 1)
                .containsEntry(Rank.FIFTH, 1)
                .containsEntry(Rank.NOTHING, 2);
    }

}
