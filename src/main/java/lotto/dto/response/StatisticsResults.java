package lotto.dto.response;

import java.util.List;

public record StatisticsResults(List<StatisticResult> statisticResults, float earningRate) {
}
