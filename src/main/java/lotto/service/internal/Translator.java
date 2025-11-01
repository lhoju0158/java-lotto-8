package lotto.service.internal;

import java.util.List;
import java.util.stream.Collectors;
import lotto.dto.request.UserNumbers;
import lotto.dto.response.PurchaseResult;
import lotto.dto.response.PurchasedLotto;
import lotto.vo.LottoCount;
import lotto.dto.request.Amount;
import lotto.errror.ErrorMessage;
import lotto.vo.Lottos;
import lotto.vo.UserLotto;

public final class Translator {

    private static final String DIVIDER = ",";

    private Translator() {
    }

    public static LottoCount translateToLottoCount(Amount amount) {
        int number;
        try {
            number = Integer.parseInt(amount.amount());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT_NOT_INT.getMessage());
        }
        return new LottoCount(number);
    }

    public static PurchaseResult translateToPurchasedLottos(LottoCount lottoCount, Lottos lottos) {
        List<PurchasedLotto> purchasedLottos = lottos.getLottos().stream()
                .map(lotto -> new PurchasedLotto(lotto.getNumbers()))
                .toList();
        return new PurchaseResult(lottoCount.getCount(), purchasedLottos);
    }

    public static UserLotto translateToUserLotto(UserNumbers userNumbers) {
        List<String> numbersString = List.of(userNumbers.numbers().split(DIVIDER));
        try {
            return new UserLotto(
                    numbersString.stream()
                            .map(String::trim)
                            .map(Integer::parseInt)
                            .collect(Collectors.toList()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_USER_NUMBERS.getMessage(DIVIDER));
        }
    }
}
