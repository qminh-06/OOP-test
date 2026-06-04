package hust.soict.dsai.aims;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.interfaces.Playable;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.store.Store;

import java.util.Scanner;

public class Aims {
    static Scanner scanner = new Scanner(System.in);

    public static void showMenu() {
        System.out.println("\nAIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2-3: ");
    }

    public static void storeMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2-3-4: ");
    }

    public static void mediaDetailsMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2: ");
    }

    public static void cartMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter medias in cart");
        System.out.println("2. Sort medias in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2-3-4-5: ");
    }

    static void handleViewStore(Store store, Cart cart) {
        store.print();
        boolean back = false;
        while (!back) {
            storeMenu();
            int choice = Integer.parseInt(scanner.nextLine().trim());
            switch (choice) {
                case 1:
                    System.out.print("Enter media title: ");
                    String title1 = scanner.nextLine().trim();
                    Media found1 = store.searchByTitle(title1);
                    if (found1 == null) {
                        System.out.println("Media not found!");
                    } else {
                        System.out.println(found1.toString());
                        // Sub-menu chi tiết
                        boolean backDetail = false;
                        while (!backDetail) {
                            mediaDetailsMenu();
                            int c = Integer.parseInt(scanner.nextLine().trim());
                            if (c == 1) {
                                cart.addMedia(found1);
                            } else if (c == 2) {
                                if (found1 instanceof Playable) {
                                    try {
                                        ((Playable) found1).play();
                                    } catch (PlayerException e) {
                                        System.err.println(e.getMessage());
                                    }
                                } else {
                                    System.out.println("This media cannot be played!");
                                }
                            } else {
                                backDetail = true;
                            }
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter media title to add to cart: ");
                    String title2 = scanner.nextLine().trim();
                    Media found2 = store.searchByTitle(title2);
                    if (found2 == null) {
                        System.out.println("Media not found!");
                    } else {
                        cart.addMedia(found2);
                    }
                    break;

                case 3:
                    System.out.print("Enter media title to play: ");
                    String title3 = scanner.nextLine().trim();
                    Media found3 = store.searchByTitle(title3);
                    if (found3 == null) {
                        System.out.println("Media not found!");
                    } else if (found3 instanceof Playable) {
                        try {
                            ((Playable) found3).play();
                        } catch (PlayerException e) {
                            System.err.println(e.getMessage());
                        }
                    } else {
                        System.out.println("This media cannot be played!");
                    }
                    break;

                case 4:
                    cart.print();
                    break;

                case 0:
                    back = true;
                    break;
            }
        }
    }

    static void handleUpdateStore(Store store) {
        System.out.println("1. Add media to store");
        System.out.println("2. Remove media from store");
        System.out.print("Choose: ");
        int choice = Integer.parseInt(scanner.nextLine().trim());

        if (choice == 1) {
            System.out.println("Type: 1-DVD  2-Book  3-CD");
            System.out.print("Choose: ");
            int type = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Title: ");
            String title = scanner.nextLine().trim();
            System.out.print("Category: ");
            String cat = scanner.nextLine().trim();
            System.out.print("Cost: ");
            float cost = Float.parseFloat(scanner.nextLine().trim());

            if (type == 1) {
                System.out.print("Director: ");
                String dir = scanner.nextLine().trim();
                System.out.print("Length: ");
                int len = Integer.parseInt(scanner.nextLine().trim());
                store.addMedia(new DigitalVideoDisc(
                    title, cat, dir, len, cost));
            } else if (type == 2) {
                Book b = new Book();
                b.setTitle(title);
                b.setCategory(cat);
                b.setCost(cost);
                store.addMedia(b);
            } else if (type == 3) {
                System.out.print("Artist: ");
                String artist = scanner.nextLine().trim();
                System.out.print("Director: ");
                String dir = scanner.nextLine().trim();
                CompactDisc cd = new CompactDisc(
                    0, title, cat, cost, dir, artist);
                store.addMedia(cd);
            }
        } else if (choice == 2) {
            System.out.print("Enter title to remove: ");
            String title = scanner.nextLine().trim();
            Media found = store.searchByTitle(title);
            if (found == null) {
                System.out.println("Media not found!");
            } else {
                store.removeMedia(found);
            }
        }
    }

    static void handleViewCart(Cart cart) {
        cart.print();
        boolean back = false;
        while (!back) {
            cartMenu();
            int choice = Integer.parseInt(scanner.nextLine().trim());
            switch (choice) {
                case 1: // Filter
                    System.out.println("Filter by: 1-ID  2-Title");
                    System.out.print("Choose: ");
                    int f = Integer.parseInt(scanner.nextLine().trim());
                    if (f == 1) {
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        Media m = cart.searchById(id);
                        System.out.println(m != null ? m : "Not found.");
                    } else {
                        System.out.print("Enter title: ");
                        String t = scanner.nextLine().trim();
                        Media m = cart.searchByTitle(t);
                        System.out.println(m != null ? m : "Not found.");
                    }
                    break;

                case 2: // Sort
                    System.out.println("Sort by: 1-Title  2-Cost");
                    System.out.print("Choose: ");
                    int s = Integer.parseInt(scanner.nextLine().trim());
                    if (s == 1) cart.sortByTitleCost();
                    else cart.sortByCostTitle();
                    cart.print();
                    break;

                case 3: // Remove
                    System.out.print("Enter title to remove: ");
                    String title = scanner.nextLine().trim();
                    Media found = cart.searchByTitle(title);
                    if (found == null) System.out.println("Not found!");
                    else cart.removeMedia(found);
                    break;

                case 4: // Play
                    System.out.print("Enter title to play: ");
                    String pt = scanner.nextLine().trim();
                    Media pm = cart.searchByTitle(pt);
                    if (pm == null) System.out.println("Not found!");
                    else if (pm instanceof Playable) {
                        try {
                            ((Playable) pm).play();
                        } catch (PlayerException e) {
                            System.err.println(e.getMessage());
                        }
                    }                    
                    else System.out.println("Cannot be played!");
                    break;

                case 5: // Place order
                    System.out.println("Order placed successfully!");
                    System.out.println("Cart is now empty.");
                    cart.getItemsOrdered().clear();
                    back = true;
                    break;

                case 0:
                    back = true;
                    break;
            }
        }
    }

    public static void main(String[] args) {
        Store store = new Store();
        Cart cart = new Cart();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc(
            "Inception", "Sci-Fi", "Christopher Nolan", 148, 59000);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc(
            "Avatar", "Action", "James Cameron", 162, 49000);

        Book book1 = new Book(3, "Clean Code", "Technology", 35000);
        book1.addAuthor("Robert C. Martin");

        CompactDisc cd1 = new CompactDisc(4, "Abbey Road", "Rock", 45000, "George Martin", "The Beatles");
        cd1.addTrack(new Track("Come Together", 259));
        cd1.addTrack(new Track("Something", 182));

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(book1);
        store.addMedia(cd1);

        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine().trim());
            switch (choice) {
                case 1:
                    handleViewStore(store, cart);
                    break;
                case 2:
                    handleUpdateStore(store);
                    break;
                case 3:
                    handleViewCart(cart);
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
            }
        }
        scanner.close();
    }
}