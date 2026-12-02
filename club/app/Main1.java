package club.app;

import club.model.BasicMembership1;
import club.model.FreezeLimitException1;
import club.model.Freezable1;
import club.model.InvalidDurationException1;
import club.model.Membership1;
import club.model.PremiumMembership1;

public class Main1 {
    public static void main(String[] args)
    {

        Membership1[] members = new Membership1[4];
        members[0] = new BasicMembership1("Asha", 3);
        members[1] = new BasicMembership1("Ravi");
        members[2] = new PremiumMembership1("Meera", 6);
        members[3] = new PremiumMembership1("Karan", 12);

        for (Membership1 m : members) {
            System.out.println("Created: " + m.receipt());
        }

        try {
            new BasicMembership1("Tina", 0);
        } catch (InvalidDurationException1 e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        String[] names = {"Meera", "Meera", "Karan", "Asha"};
        int[] days = {20, 15, 30, 10};

        for (int i = 0; i < names.length; i++) {
            Membership1 m = null;
            for (Membership1 x : members) {
                if (x.getName().equals(names[i])) {
                    m = x;
                    break;
                }
            }

            if (m instanceof Freezable1) {
                Freezable1 f = (Freezable1) m;
                try {
                    f.freeze(days[i]);
                    System.out.println(m.getName() + ": frozen " + days[i] + " day(s)");
                } catch (FreezeLimitException1 e) {
                    System.out.println(m.getName() + ": " + e.getMessage());
                }
            } else {
                System.out.println(m.getName() + ": freezing not available for " + m.type());
            }
        }

        double total = 0;
        for (Membership1 m : members) {
            total += m.totalFee();
        }
        System.out.println("Memberships created: " + Membership1.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", total));
    }
}
