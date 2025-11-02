package lotto.dto.response;

public record StatisticResult
        (int matchCount, boolean bonusMatch, int prizeMoney, int lottoCount) {
}
