package com.bank.app;
//A receipt printer with a fixed skeleton
public class Exercise3 {
    public static void main(String[] args) {
        Receipt[] receipts = {
                new ItemisedReceipt("COFFEE CORNER", 6.80),
                new SummaryReceipt("STATION KIOSK", 12.50, 4)
        };

        for (Receipt receipt : receipts) {
            receipt.print();
            System.out.println();
        }
    }
}

class Receipt {
    private final String shop;
    private final double total;

    public Receipt(String shop, double total) {
        this.shop = shop;
        this.total = total;
    }

    protected String getShop() {
        return shop;
    }

    protected double getTotal() {
        return total;
    }

    public final void print() {
        header();
        body();
        beforeTotal();
        footer();
    }

    protected void header() {
        System.out.println("============================");
        System.out.printf("%16s%n", shop);
        System.out.println("============================");
    }

//body() is protected as an internal step of the template method, and it should be called as print() instead of body().
    protected void body() {
    }

    protected void beforeTotal() {
    }

    protected void footer() {
        System.out.println("----------------------------");
        System.out.printf("TOTAL EUR %16.2f%n", total);
        System.out.println("============================");
    }
}

class ItemisedReceipt extends Receipt {

    public ItemisedReceipt(String shop, double total) {
        super(shop, total);
    }

    @Override
    protected void body() {
        System.out.printf("%-20s %7.2f%n", "Espresso", 3.40);
        System.out.printf("%-20s %7.2f%n", "Cinnamon bun", 2.60);
        System.out.printf("%-20s %7.2f%n", "Sparkling water", 1.80);
    }

    @Override
    protected void beforeTotal() {
        System.out.printf("%-20s %7.2f%n", "Discount", -1.00);
    }
}

class SummaryReceipt extends Receipt {
    private final int itemCount;

    public SummaryReceipt(String shop, double total, int itemCount) {
        super(shop, total);
        this.itemCount = itemCount;
    }

    @Override
    protected void body() {
        System.out.printf("Items purchased %12d%n", itemCount);
    }
}