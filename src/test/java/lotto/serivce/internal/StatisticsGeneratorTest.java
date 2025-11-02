package lotto.serivce.internal;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.Map;
import lotto.service.internal.StatisticsGenerator;
import lotto.vo.Rank;
import org.junit.jupiter.api.Test;

public class StatisticsGeneratorTest {
    @Test
    public void 당첨_통계_내기() {
        // given
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);
        Rank rank = Rank.FIFTH;
        for (Rank r : Rank.values()) {
            results.put(r, 0);
        }
        results.put(rank, results.get(rank) + 1);

        // when
        float earningRate = StatisticsGenerator.calculateEarningRate(results, rank.getPrize());

        // when
        assertThat(100.0f).isEqualTo(earningRate);
    }
}
