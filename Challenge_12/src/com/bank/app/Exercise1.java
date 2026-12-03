package com.bank.app;
import java.util.Locale;
//The self-checkout scale
public class Exercise1 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.ENGLISH);
        Scale s1 = new Scale("SC-4471");
        s1.place(842);

        SelfCheckout till3 = new SelfCheckout(s1, "Kassa 3");
        System.out.println(till3.receiptLine("Apples", 2.49));

        Scale s2 = new Scale("SC-9002");
        s2.place(1560);
        s2.calibrate(4);

        System.out.println("Scale " + s2.serial() + " drift: " + s2.driftGrams + " g");

        SelfCheckout till7 = new SelfCheckout(s2, "Kassa 7");
        System.out.println(till7.receiptLine("Potatoes", 1.79));
        System.out.println(till3.tillName() + " forwards 1 operation; Scale " + s1.serial() + " publishes 4.");

        LoggingScale loggingScale = new LoggingScale(s1);
        SelfCheckout bonusTill = new SelfCheckout(loggingScale, "Kassa 3");
        System.out.println("BONUS: " + bonusTill.receiptLine("Apples", 2.49));
    }
}

class Scale {

    private final String serial;
    private int panGrams;
    int driftGrams;

    public Scale(String serial) {
        this.serial = serial;
    }

    void place(int grams) {
        this.panGrams = grams;
    }

    String serial() {
        return serial;
    }

    protected void calibrate(int grams) {
        this.driftGrams = grams;
    }

    public int weighGrams() {
        return panGrams + driftGrams;
    }
}

class SelfCheckout {

    private final Scale scale;
    private final String tillName;

    public SelfCheckout(Scale scale, String tillName) {
        this.scale = scale;
        this.tillName = tillName;
    }

    public String tillName() {
        return tillName;
    }

    public String receiptLine(String product, double eurPerKg) {
        double kilograms = scale.weighGrams() / 1000.0;
        double total = kilograms * eurPerKg;

        return String.format("%s: %s %.3f kg x %.2f EUR/kg = %.2f EUR", tillName, product, kilograms, eurPerKg, total);
    }
}

class LoggingScale extends Scale {

    private final Scale inner;

    public LoggingScale(Scale inner) {
        super(inner.serial());
        this.inner = inner;
    }

    @Override
    public int weighGrams() {
        System.out.println("BONUS: " + inner.serial() + " read");
        return inner.weighGrams();
    }
}