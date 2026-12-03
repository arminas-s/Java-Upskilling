package com.bank.app;
import java.util.Locale;
//Receipts at Balti Jaama Turg
abstract class Receipt {
    private final String shopName;
    private final double total;

    public Receipt(String shopName, double total) {
        this.shopName = shopName;
        this.total = total;
    }

    public final void print() {
        header();
        body();
        beforeTotal();
        footer();
    }

    protected void header() {
        System.out.println("============================");
        System.out.printf("%7s%s%n", "", shopName);
        System.out.println("============================");
    }

    protected abstract void body();

    protected void beforeTotal() {
    }

    protected void footer() {
        System.out.println("----------------------------");
        System.out.printf("TOTAL EUR %18.2f%n", total);
        System.out.println("============================");
    }
}

class ItemisedReceipt extends Receipt {
    private final String[] items;
    private final double[] prices;
    private final double discount;

    public ItemisedReceipt(String shopName, double total, String[] items, double[] prices, double discount) {
        super(shopName, total);
        this.items = items;
        this.prices = prices;
        this.discount = discount;
    }

    @Override
    protected void body() {
        for (int i = 0; i < items.length; i++) {
            System.out.printf("%-20s %7.2f%n", items[i], prices[i]);
        }
    }

    @Override
    protected void beforeTotal() {
        System.out.printf("%-20s %7.2f%n", "Discount", -discount);
    }
}

class SummaryReceipt extends Receipt {
    private final int itemCount;

    public SummaryReceipt(String shopName, double total, int itemCount) {
        super(shopName, total);
        this.itemCount = itemCount;
    }

    @Override
    protected void body() {
        System.out.printf("%-20s %7d%n", "Items purchased", itemCount);
    }
}

/*
When SummaryReceipt declares its own print() method, the compiler throws:
"print() in SummaryReceipt cannot override print() in Receipt overridden method is final"
*/

public class ReceiptPrinter {
    public static void main(String[] args) {
        Locale.setDefault(Locale.ENGLISH);

        Receipt[] receipts = {
                new ItemisedReceipt("COFFEE CORNER",6.80,
                        new String[]{
                                "Espresso",
                                "Cinnamon bun",
                                "Sparkling water"
                        },
                        new double[]{
                                3.40,
                                2.60,
                                1.80
                        },
                        1.00
                ),

        new SummaryReceipt(
                "STATION KIOSK",
                12.50,
                4
        )
};

        for (Receipt r : receipts) {
            r.print();
            System.out.println();
        }
    }
}