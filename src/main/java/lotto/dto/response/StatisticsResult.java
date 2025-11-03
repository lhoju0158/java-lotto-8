package lotto.dto.response;

public record StatisticsResult
        (int matchCount, boolean bonusMatch, int prizeMoney, int lottoCount) {
}
