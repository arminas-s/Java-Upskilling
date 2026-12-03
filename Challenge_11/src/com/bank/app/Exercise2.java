package com.bank.app;
import java.util.Objects;
//A value type that behaves
public class Exercise2 {
    public static void main(String[] args) {
        GeoPoint a = new GeoPoint(594370, 247536);
        GeoPoint b = new GeoPoint(594370, 247536);
        GeoPoint c = new GeoPoint(593293, 180686);

        System.out.println("Three points, each created with its own new:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println();
        System.out.println("Stored as whole units of 1/10000 degree, so nothing drifts:");
        System.out.println("a: latMicro=" + a.getLatMicro() + " lonMicro=" + a.getLonMicro());
        System.out.println("c: latMicro=" + c.getLatMicro() + " lonMicro=" + c.getLonMicro());
        System.out.println();
        System.out.println("Test a vs b a vs c");
        System.out.println("----------------------------------");
        System.out.printf("%-20s %-7b %-7b%n", "==", a == b, a == c);
        System.out.printf("%-20s %-7b %-7b%n", "equals", a.equals(b), a.equals(c));
        System.out.printf("%-20s %-7b %-7b%n", "same hashCode", a.hashCode() == b.hashCode(),
                a.hashCode() == c.hashCode());
        System.out.println();
        System.out.println("hashCode values: a=" + a.hashCode() + " b=" + b.hashCode() + " c=" + c.hashCode());
        System.out.println();
        System.out.println("equals() answers false instead of throwing:");
        System.out.println("a.equals(null) -> " + a.equals(null));
        System.out.println("a.equals(\"59.4370\") -> " + a.equals("59.4370"));

        GeoPoint factoryPoint = GeoPoint.of(59.437, 24.7536);

        System.out.println();
        System.out.println("The factory takes degrees, scales them up and rounds:");
        System.out.println("GeoPoint.of(59.437, 24.7536) = " + factoryPoint);

        System.out.println("BONUS: of(59.437, 24.7536).equals(a) -> " + factoryPoint.equals(a) + " (same hashCode: "
                        + (factoryPoint.hashCode() == a.hashCode()) + ")");
    }
}

class GeoPoint {
    private final int latMicro;
    private final int lonMicro;

    public GeoPoint(int latMicro, int lonMicro) {
        this.latMicro = latMicro;
        this.lonMicro = lonMicro;
    }

    public int getLatMicro() {
        return latMicro;
    }

    public int getLonMicro() {
        return lonMicro;
    }

    public static GeoPoint of(double lat, double lon) {
        return new GeoPoint((int) Math.round(lat * 10000), (int) Math.round(lon * 10000));
    }

    @Override
    public String toString() {
        return String.format("GeoPoint(lat=%.4f, lon=%.4f)", latMicro / 10000.0, lonMicro / 10000.0);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        GeoPoint other = (GeoPoint) o;

        return latMicro == other.latMicro && lonMicro == other.lonMicro;
    }

    @Override
    public int hashCode() {
        return Objects.hash(latMicro, lonMicro);
    }
}