package club.model;

public class BasicMembership1 extends Membership1 {

    public BasicMembership1(String name, int months) {
        super(name, months);
    }

    public BasicMembership1(String name) {
        super(name);
    }

    @Override
    public String type() {
        return "BASIC";
    }

    @Override
    protected double monthlyFee() {
        return 1000;
    }
}