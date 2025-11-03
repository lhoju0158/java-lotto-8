package lotto.vo;

import java.util.Map;
import java.util.stream.Stream;
import lotto.error.ErrorMessage;

public class Statistics {
    private final Map<Rank, Integer> results;

    public Statistics(Map<Rank, Integer> results) {
        this.results = results;
    }

    public float calculateEarningRate(Amount amount) {
        long totalWinnings = getTotalWinnings();
        int totalCost = amount.getAmount();
        if (totalCost <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT.getMessage());
        }
        return ((float) totalWinnings / totalCost) * 100.0f;
    }

    private long getTotalWinnings() {
        return Stream.of(Rank.values())
                .filter(rank -> rank != Rank.NOTHING)
                .mapToLong(rank -> (long) rank.getPrize() * results.get(rank))
                .sum();
    }
}
