package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.vo.Amount;
import lotto.vo.BonusNumber;
import lotto.vo.WinningLotto;
import lotto.vo.WinningNumber;

public final class InputView {
    private static final String AMOUNT_PROMPT = "구입금액을 입력해 주세요.";
    private static final String WINNING_PROMPT = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_PROMPT = "\n보너스 번호를 입력해 주세요.";
    private static final String RETRY_PROMPT = "다시 입력해주세요.\n";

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
        WinningNumber winningNumber;
        BonusNumber bonusNumber;
        while (true) {
            try {
                System.out.println(WINNING_PROMPT);
                winningNumber = WinningNumber.of(Console.readLine());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                System.out.println(RETRY_PROMPT);
            }
        }
        while (true) {
            try {
                System.out.println(BONUS_NUMBER_PROMPT);
                bonusNumber = BonusNumber.of(Console.readLine());
                return new WinningLotto(winningNumber, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                System.out.println(RETRY_PROMPT);
            }
        }
    }
}
