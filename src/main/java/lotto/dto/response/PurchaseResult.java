package lotto.dto.response;

import java.util.List;

public record PurchaseResult(int count, List<PurchasedLotto> purchasedLottos) {
}
