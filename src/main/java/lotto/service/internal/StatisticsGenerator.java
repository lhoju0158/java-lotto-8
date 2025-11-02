package lotto.service.internal;


import java.util.Map;
import java.util.stream.Stream;
import lotto.vo.Rank;

public final class StatisticsGenerator {
    private StatisticsGenerator() {
    }

    public static float calculateEarningRate(Map<Rank, Integer> results, int amount) {
        long proceed = Stream.of(Rank.values())
                .filter(rank -> rank != Rank.NOTHING)
                .mapToLong(rank -> (long) rank.getPrize() * results.get(rank))
                .sum();

        return ((float) proceed / amount) * 100.0f;
    }
}
