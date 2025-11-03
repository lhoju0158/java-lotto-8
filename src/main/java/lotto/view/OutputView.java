package lotto.view;

import java.text.NumberFormat;
import java.util.stream.Collectors;
import lotto.dto.response.PurchaseResult;
import lotto.dto.response.PurchasedLotto;
import lotto.dto.response.StatisticsResult;
import lotto.dto.response.StatisticsResults;

public final class OutputView {
    private static final String PURCHASE_RESULT = "\n%d개를 구매했습니다.\n";
    private static final String DIVIDER = ", ";
    private static final String PREFIX = "[";
    private static final String SUFFIX = "]\n";
    private static final NumberFormat NUMBER_FORMAT = NumberFormat.getNumberInstance();
    private static final String WINNING_STATISTIC = "\n당첨 통계\n---\n";
    private static final String MATCH_COUNT_FORM = "%d개 일치";
    private static final String BONUS_MATCH_FORM = ", 보너스 볼 일치";
    private static final String PRIZE_MONEY_FORM = " (%s원)";
    private static final String LOTTO_COUNT_FORM = " - %d개\n";
    private static final String EARNING_RATE_FORM = "총 수익률은 %,.1f%%입니다.";

    private OutputView() {

    }

    public static void printPurchaseResult(PurchaseResult result) {
        System.out.printf(PURCHASE_RESULT, result.count());
        for (int i = 0; i < result.count(); i++) {
            printSinglePurchaseResult(result.purchasedLottos().get(i));
        }
        System.out.println();
    }

    public static void printStatisticsResult(StatisticsResults results) {
        System.out.print(WINNING_STATISTIC);

        for (StatisticsResult result : results.statisticsResults()) {
            printSingleResult(result);
        }

        System.out.printf(EARNING_RATE_FORM, results.earningRate());
    }

    private static void printSinglePurchaseResult(PurchasedLotto lotto) {
        String formattedNumbers = lotto.numbers().stream()
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(DIVIDER));
        System.out.print(PREFIX + formattedNumbers + SUFFIX);
    }


    private static void printSingleResult(StatisticsResult result) {
        int match = result.matchCount();
        boolean bonus = result.bonusMatch();
        int price = result.prizeMoney();
        int lottoCount = result.lottoCount();

        System.out.printf(MATCH_COUNT_FORM, match);
        if (bonus) {
            System.out.printf(BONUS_MATCH_FORM);
        }
        System.out.printf(PRIZE_MONEY_FORM, NUMBER_FORMAT.format(price));
        System.out.printf(LOTTO_COUNT_FORM, lottoCount);
    }
}
