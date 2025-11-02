package lotto.domain;

public class Prize {
    private final long amount;

    public Prize(long amount) {
        this.amount = amount;
    }

    public static Prize from(long amount) {
        return new Prize(amount);
    }

    public long getAmount() {
        return amount;
    }
}
