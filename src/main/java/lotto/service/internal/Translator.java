package lotto.service.internal;

import lotto.domain.LottoCount;
import lotto.dto.request.Amount;
import lotto.errror.ErrorMessage;

public class Translator {
    public LottoCount traslateAmountToLottoCount(Amount amount) {
        int number;
        try {
            number = Integer.parseInt(amount.amount());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT_NOT_INT.getMessage());
        }
        return new LottoCount(number);
    }
}
