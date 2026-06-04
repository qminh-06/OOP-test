package hust.soict.dsai.aims.cart;

import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.exception.LimitExceededException;
import java.util.Collections;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    private ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();
    public void addMedia(Media media) {
        try {
            if (itemsOrdered.size() >= MAX_NUMBERS_ORDERED) {
                throw new LimitExceededException("ERROR: Cart is full!" + MAX_NUMBERS_ORDERED + " items allowed.");
            } else if (itemsOrdered.contains(media)) {
                System.out.println(
                    media.getTitle() + " is already in cart!");
            } else {
                itemsOrdered.add(media);
                System.out.println("Media added to cart. " + "Number of items: " + itemsOrdered.size());
            }
        } catch (LimitExceededException e) {
            System.err.println(e.getMessage());
        }
    }
    public void removeMedia(Media media) {
        if (itemsOrdered.contains(media)) {
            itemsOrdered.remove(media);
            System.out.println(media.getTitle() + " removed from cart.");
        } else {
            System.out.println(media.getTitle() + " is not in cart!");
        }
    }
    public float totalCost() {
        float total = 0;
        for (Media m : itemsOrdered) {
            total += m.getCost();
        }
        return total;
    }
    public Media searchById(int id) {
        for (Media m : itemsOrdered) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    public Media searchByTitle(String title) {
        for (Media m : itemsOrdered) {
            if (m.getTitle().equalsIgnoreCase(title)) return m;
        }
        return null;
    }

    public void sortByTitleCost() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
    }

    public void sortByCostTitle() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
    }

    public void print() {
        System.out.println("***********************CART***********************");
        System.out.printf("%-4s %-30s %-10s%n", "No.", "Title", "Cost");
        int i = 1;
        for (Media m : itemsOrdered) {
            System.out.printf("%-4d %-30s %-10.1f%n",
                i++, m.getTitle(), m.getCost());
        }
        System.out.printf("Total cost: %.1f$%n", totalCost());
    }
    public ObservableList<Media> getItemsOrdered() {
        return itemsOrdered;
    }
}