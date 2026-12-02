package club.model;

public class PremiumMembership1 extends Membership1 implements Freezable1 {
    private int frozenDays = 0;

    public PremiumMembership1(String name, int months) {
        super(name, months);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return 2500;
    }

    @Override
    public double totalFee() {
        double total = super.totalFee();
        if (getMonths() >= 6) {
            total = total - total * 0.10;
        }
        return total;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException1 {
        if (frozenDays + days > MAX_FREEZE_DAYS) {
            throw new FreezeLimitException1(
                "Freeze limit exceeded: only " + (MAX_FREEZE_DAYS - frozenDays)
                + " day(s) left");
        }
        frozenDays += days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}
