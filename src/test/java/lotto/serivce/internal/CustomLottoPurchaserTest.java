package lotto.serivce.internal;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.service.internal.CustomLottoPurchaser;
import lotto.vo.LottoCount;
import lotto.entity.Lottos;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class CustomLottoPurchaserTest {
    private static CustomLottoPurchaser purchaser;
    private static final int START = 1;
    private static final int END = 45;
    private static final int SIZE = 6;

    @BeforeAll
    public static void setUp() {
        purchaser = new CustomLottoPurchaser();
    }

    @Test
    public void 생성_범위_확인() {
        // given
        LottoCount lottoCount = new LottoCount(1000);

        // when
        Lottos lottos = purchaser.purchase(lottoCount);

        // then
        assertThat(lottos.getLottos().stream()
                .flatMap(lotto -> lotto.getNumbers().stream())
                .allMatch(number -> number >= START && number <= END)
        ).isTrue();
    }

    @Test
    public void 하나의_로또가_6개인지_확인() {
        // given
        LottoCount lottoCount = new LottoCount(1000);

        // when
        Lottos lottos = purchaser.purchase(lottoCount);

        // then
        assertThat(lottos.getLottos().stream()
                .allMatch(lotto -> lotto.getNumbers().size() == SIZE)
        ).isTrue();
    }

    @Test
    public void 로또의_개수_확인() {
        // given
        LottoCount lottoCount = new LottoCount(1000);

        // when
        Lottos lottos = purchaser.purchase(lottoCount);

        // then
        assertThat(lottos.getLottos().size()).isEqualTo(1);
    }
}
