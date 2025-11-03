package lotto.vo;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

public class StatisticsTest {
    @Test
    public void 수익률_옳은_입력() {
        // given
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);
        for (Rank r : Rank.values()) {
            results.put(r, 0);
        }
        results.put(Rank.FIFTH, 1);

        Amount amount = Amount.of(Integer.toString(Rank.FIFTH.getPrize()));

        // when
        Statistics statistics = new Statistics(results);
        float earningRate = statistics.calculateEarningRate(amount);

        // then
        assertThat(earningRate).isEqualTo(100.0f);
    }
}
