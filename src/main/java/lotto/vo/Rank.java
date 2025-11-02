package lotto.vo;

public enum Rank {
    FIRST(6, 2000000000),
    SECOND(5, 30000000),
    THIRD(5, 1500000),
    FOURTH(4, 50000),
    FIFTH(3, 5000),
    NOTHING(0, 0);

    private final int match;
    private final int prize;

    Rank(int match, int prize) {
        this.match = match;
        this.prize = prize;
    }

    public static Rank getRank(int match, boolean isMatch) {
        if (match == 6) {
            return FIRST;
        }
        if (match == 5) {
            if (isMatch) {
                return SECOND;
            }
            return THIRD;
        }
        if (match == 4) {
            return FOURTH;
        }
        if (match == 3) {
            return FIFTH;
        }
        return NOTHING;
    }
}
