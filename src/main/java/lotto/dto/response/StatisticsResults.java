package lotto.dto.response;

import java.util.List;

public record StatisticsResults(List<StatisticsResult> statisticsResults, float earningRate) {
}
