package com.bank.app;
//A library catalogue
public class Exercise1 {
    public static void main(String[] args) {
        Book book = new Book("Kalevipoeg",1862,"Friedrich Reinhold Kreutzwald");
        Dvd dvd = new Dvd("The Singing Revolution",2006,94);

        LibraryItem[] catalogue = {book, dvd};

        System.out.println("The catalogue holds " + catalogue.length + " items:");

        for (int i = 0; i < catalogue.length; i++) {
            System.out.println(" " + (i + 1) + ". " + catalogue[i].describe());
        }

        System.out.println();
        System.out.println("BONUS: ");

        for (LibraryItem item : catalogue) {
            System.out.println(" " + item.shelfLabel() + " " + item.describe());
        }
    }
}

class LibraryItem {
    private String title;
    private int year;

    public LibraryItem(String title, int year) {
        this.title = title;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public String describe() {
        return title + " (" + year + ")";
    }

// the method is final, so subclasses cannot override it and all library items format shelf labels the same
    public final String shelfLabel() {
        String prefix = title.length() >= 3
                ? title.substring(0, 3)
                : title;
        return prefix.toUpperCase() + "-" + year;
    }
}

class Book extends LibraryItem {
    private String author;

    public Book(String title, int year, String author) {
        super(title, year);
        this.author = author;
    }

    @Override
    public String describe() {
        return super.describe() + " by " + author;
    }
}

class Dvd extends LibraryItem {
    private int minutes;

    public Dvd(String title, int year, int minutes) {
        super(title, year);
        this.minutes = minutes;
    }

    @Override
    public String describe() {
        return super.describe() + " - " + minutes + " min";
    }
}
