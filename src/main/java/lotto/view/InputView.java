package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.vo.Amount;
import lotto.vo.WinningLotto;

public final class InputView {
    private static final String AMOUNT_PROMPT = "구입금액을 입력해 주세요.";
    private static final String WINNING_PROMPT = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_PROMPT = "\n보너스 번호를 입력해 주세요.";
    private static final String RETRY_PROMPT = "\n다시 입력해주세요.\n";

    private InputView() {
    }

    public static Amount readAmount() {
        while (true) {
            try {
                System.out.println(AMOUNT_PROMPT);
                return Amount.of(Console.readLine());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                System.out.println(RETRY_PROMPT);
            }
        }
    }

    public static WinningLotto readWinningLotto() {
        while (true) {
            try {
                System.out.println(WINNING_PROMPT);
                String userNumbers = Console.readLine();
                System.out.println(BONUS_NUMBER_PROMPT);
                String bonus = Console.readLine();
                return WinningLotto.of(userNumbers, bonus);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                System.out.println(RETRY_PROMPT);
            }
        }
    }
}
