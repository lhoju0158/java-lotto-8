package lotto.vo;

import java.util.List;
import lotto.entity.Lotto;
import lotto.error.ErrorMessage;

public class WinningLotto {
    private final WinningNumber winningNumber;
    private final BonusNumber bonusNumber;

    public WinningLotto(WinningNumber winningNumber, BonusNumber bonusNumber) {
        validate(winningNumber, bonusNumber);
        this.winningNumber = winningNumber;
        this.bonusNumber = bonusNumber;
    }

    private void validate(WinningNumber winningNumber, BonusNumber bonusNumber) {
        if (winningNumber.getNumbers().contains(bonusNumber.getNumber())) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_WINNING_LOTTO
                            .getMessage(Integer.toString(bonusNumber.getNumber())));
        }
    }

    public BonusNumber getBonusNumber() {
        return bonusNumber;
    }

    public WinningNumber getWinningNumber() {
        return winningNumber;
    }

}
