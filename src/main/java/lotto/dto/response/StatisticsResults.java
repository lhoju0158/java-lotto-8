package lotto.dto.response;

import java.util.List;

public record StatisticsResult(List<SingleStatisticResult> singleStatisticResults, String earningRate) {
}
