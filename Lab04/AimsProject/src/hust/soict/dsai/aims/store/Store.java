package hust.soict.dsai.aims.store;

import hust.soict.dsai.aims.media.Media;
import java.util.ArrayList;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();
    public void addMedia(Media media) {
        if (itemsInStore.contains(media)) {
            System.out.println(media.getTitle() + " is already in the store!");
        } else {
            itemsInStore.add(media);
            System.out.println(media.getTitle() + " added to store.");
        }
    }

    public void removeMedia(Media media) {
        if (itemsInStore.contains(media)) {
            itemsInStore.remove(media);
            System.out.println(media.getTitle() + " removed from store.");
        } else {
            System.out.println(media.getTitle() + " is not in the store!");
        }
    }
    public Media searchByTitle(String title) {
        for (Media m : itemsInStore) {
            if (m.getTitle().equalsIgnoreCase(title)) return m;
        }
        return null;
    }
    public void print() {
        System.out.println("***********************STORE**********************");
        System.out.printf("%-4s %-30s %-10s %-10s%n",
            "No.", "Title", "Type", "Cost");
        System.out.println("--------------------------------------------------");
        int i = 1;
        for (Media m : itemsInStore) {
            String type = m.getClass().getSimpleName();
            System.out.printf("%-4d %-30s %-10s %-10.1f%n",
                i++, m.getTitle(), type, m.getCost());
        }
        System.out.println("**************************************************");
    }
    public ArrayList<Media> getItemsInStore() {
        return itemsInStore;
    }
}