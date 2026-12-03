package com.bank.app;
import java.util.Locale;
//Berths at Noblessner
abstract class Berth {
    protected int berthNumber;
    protected double boatLength;

    public Berth(int berthNumber, double boatLength) {
        this.berthNumber = berthNumber;
        this.boatLength = boatLength;
    }

    public abstract double seasonFee();

    public abstract String kind();

    public double feeFor(int seasons) {
        if (seasons <= 0) {
            return 0.0;
        }

        double fee = 0.0;

        for (int i = 1; i <= seasons; i++) {
            if (i <= 2) {
                fee += seasonFee();
            } else {
                fee += seasonFee() * 0.9;
            }
        }

        return fee;
    }

    public void printLine() {
        System.out.printf("%-13s berth %2d %5.1f m %8.2f EUR%n", kind(), berthNumber, boatLength, seasonFee());
    }
}

class SailingBerth extends Berth {
    public SailingBerth(int berthNumber, double boatLength) {
        super(berthNumber, boatLength);
    }

    @Override
    public double seasonFee() {
        return 48 * boatLength;
    }

    @Override
    public String kind() {
        return "sailing boat";
    }
}

class MotorBerth extends Berth {
    public MotorBerth(int berthNumber, double boatLength) {
        super(berthNumber, boatLength);
    }

    @Override
    public double seasonFee() {
        return 60 * boatLength + 150;
    }

    @Override
    public String kind() {
        return "motorboat";
    }
}

/*
When super(...) is left from MotorBerth constructor the compiler throws the error:
"constructor Berth in class Berth cannot be applied to given types;
required: int,double
found: no arguments
reason: actual and formal argument lists differ in length"
*/

class DinghyBerth extends Berth {
    public DinghyBerth(int berthNumber, double boatLength) {
        super(berthNumber, boatLength);
    }

    @Override
    public double seasonFee() {
        return 90.0;
    }

    @Override
    public String kind() {
        return "dinghy";
    }
}

public class NoblessnerBerths {
    public static void main(String[] args) {
        Locale.setDefault(Locale.ENGLISH);

        Berth[] berths = {
                new SailingBerth(14, 11.5),
                new MotorBerth(27, 8.0)
        };

        for (Berth b : berths) {
            b.printLine();
        }

        for (Berth b : berths) {
            System.out.printf("Three seasons, berth %d: %.2f EUR%n", b.berthNumber, b.feeFor(3));
        }

        System.out.println("BONUS:");

        Berth[] allBerths = {
                new SailingBerth(14, 11.5),
                new MotorBerth(27, 8.0),
                new DinghyBerth(3, 4.2)
        };

        for (Berth b : allBerths) {
            b.printLine();
        }
    }
}