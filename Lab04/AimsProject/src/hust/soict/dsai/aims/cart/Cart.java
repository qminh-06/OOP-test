package hust.soict.dsai.aims.cart;

import hust.soict.dsai.aims.media.Media;
import java.util.ArrayList;
import java.util.Collections;

public class Cart {

    public static final int MAX_NUMBERS_ORDERED = 20;
    private ArrayList<Media> itemsOrdered = new ArrayList<Media>();

    public void addMedia(Media media) {
        if (itemsOrdered.size() >= MAX_NUMBERS_ORDERED) {
            System.out.println("Cart is full! Cannot add more media.");
        } else if (itemsOrdered.contains(media)) {
            System.out.println(media.getTitle() + " is already in cart!");
        } else {
            itemsOrdered.add(media);
            System.out.println("Media added to cart. " + "Number of items: " + itemsOrdered.size());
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
        System.out.println("--------------------------------------------------");
        int i = 1;
        for (Media m : itemsOrdered) {
            System.out.printf("%-4d %-30s %-10.1f%n",
                i++, m.getTitle(), m.getCost());
        }
        System.out.println("--------------------------------------------------");
        System.out.printf("Total cost: %.1f$%n", totalCost());
        System.out.println("**************************************************");
    }

    public ArrayList<Media> getItemsOrdered() {
        return itemsOrdered;
    }
}