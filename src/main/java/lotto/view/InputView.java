package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.dto.request.Amount;
import lotto.dto.request.WinningAndBonus;

public final class InputView {
    private static final String AMOUNT_PROMPT = "구입금액을 입력해 주세요.";
    private static final String WINNING_PROMPT = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_PROMPT = "\n보너스 번호를 입력해 주세요.";

    private InputView() {
    }

    public static Amount readAmount() {
        System.out.println(AMOUNT_PROMPT);
        return new Amount(Console.readLine());
    }

    public static WinningAndBonus readWinningLotto() {
        System.out.println(WINNING_PROMPT);
        String userNumbers = Console.readLine();
        System.out.println(BONUS_NUMBER_PROMPT);
        String bonus = Console.readLine();
        return new WinningAndBonus(userNumbers, bonus);
    }
}
