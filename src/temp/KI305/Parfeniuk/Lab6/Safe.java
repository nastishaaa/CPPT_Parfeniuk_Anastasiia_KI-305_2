package temp.KI305.Parfeniuk.Lab6;

import java.util.ArrayList;
import java.util.List;

/**
 * Generic class <code>Safe</code> models a container that can hold any type of items
 * implementing the {@link Comparable} interface.
 *
 * It allows storing, removing, displaying items, and finding the maximum item.
 *
 * @param <T> the type of items stored in the safe
 *
 * @author
 *  Anastasiia Parfeniuk, CompEng
 * @version 1.0
 */
public class Safe<T extends Comparable<T>> {
    private List<T> items;

    /** Default constructor that creates an empty safe. */
    public Safe() {
        items = new ArrayList<>();
    }

    /**
     * Places a new item into the safe.
     * @param item the object to add
     */
    public void addItem(T item) {
        items.add(item);
        System.out.println("Item added to safe: " + item);
    }

    /**
     * Removes the item from the safe by index.
     * @param index index of the item to remove
     */
    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            T removed = items.remove(index);
            System.out.println("Item removed from safe: " + removed);
        } else {
            System.out.println("Invalid index!");
        }
    }

    /**
     * Displays all items currently stored in the safe.
     */
    public void showItems() {
        if (items.isEmpty()) {
            System.out.println("Safe is empty.");
        } else {
            System.out.println("Items in the safe:");
            for (T item : items) {
                System.out.println(" - " + item);
            }
        }
    }

    /**
     * Finds and returns the maximum element in the safe.
     * @return the maximum item
     */
    public T findMaxItem() {
        if (items.isEmpty()) return null;

        T max = items.get(0);
        for (T item : items) {
            if (item.compareTo(max) > 0)
                max = item;
        }
        return max;
    }
}

/**
 * Class <code>Document</code> models a simple document with a name and number of pages.
 */
class Document implements Comparable<Document> {
    private String title;
    private int pages;

    public Document(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    public String getTitle() { return title; }

    public int getPages() { return pages; }

    @Override
    public int compareTo(Document other) {
        return Integer.compare(this.pages, other.pages);
    }

    @Override
    public String toString() {
        return "Document: " + title + " (" + pages + " pages)";
    }
}

/**
 * Class <code>Money</code> models an amount of money stored in the safe.
 */
class Money implements Comparable<Money> {
    private String currency;
    private double amount;

    public Money(String currency, double amount) {
        this.currency = currency;
        this.amount = amount;
    }

    public double getAmount() { return amount; }

    @Override
    public int compareTo(Money other) {
        return Double.compare(this.amount, other.amount);
    }

    @Override
    public String toString() {
        return String.format("Money: %.2f %s", amount, currency);
    }
}

/**
 * Class <code>SafeApp</code> acts as a driver for testing the {@link Safe} class.
 */
class SafeApp {
    public static void main(String[] args) {
        // Safe for documents
        Safe<Document> documentSafe = new Safe<>();
        documentSafe.addItem(new Document("Passport", 12));
        documentSafe.addItem(new Document("Contract", 35));
        documentSafe.addItem(new Document("Notebook", 50));
        documentSafe.showItems();

        Document maxDoc = documentSafe.findMaxItem();
        System.out.println("Document with the most pages: " + maxDoc);

        // Safe for money
        Safe<Money> moneySafe = new Safe<>();
        moneySafe.addItem(new Money("USD", 100.0));
        moneySafe.addItem(new Money("EUR", 250.5));
        moneySafe.addItem(new Money("UAH", 12000.0));
        moneySafe.showItems();

        Money richest = moneySafe.findMaxItem();
        System.out.println("Largest sum of money: " + richest);
    }
}
