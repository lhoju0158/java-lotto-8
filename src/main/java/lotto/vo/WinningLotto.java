package lotto.vo;

import lotto.error.ErrorMessage;

public class WinningLotto {
    private final UserLotto userLotto;
    private final BonusNumber bonusNumber;

    public WinningLotto(UserLotto userLotto, BonusNumber bonusNumber) {
        validate(userLotto, bonusNumber);
        this.userLotto = userLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validate(UserLotto userLotto, BonusNumber bonusNumber) {
        if (userLotto.getNumbers().contains(bonusNumber.getNumber())) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_WINNING_LOTTO
                            .getMessage(Integer.toString(bonusNumber.getNumber())));
        }
    }

    public UserLotto getUserLotto() {
        return userLotto;
    }

    public BonusNumber getBonusNumber() {
        return bonusNumber;
    }

}
