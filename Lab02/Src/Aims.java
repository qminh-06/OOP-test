public class Aims {
    public static void main(String[] args) {
        Cart cart = new Cart();
        DigitalVideoDisc dvd1 = new DigitalVideoDisc(
                "The Lion King", "Animation", "Allers", 87, 19.9f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc(
                "Star Wars", "Sci-Fi", "Lucas", 124, 24.9f);
        cart.addDigitalVideoDisc(dvd1);
        cart.addDigitalVideoDisc(dvd2);

        System.out.println("Total cost: " + cart.totalCost());
        cart.removeDigitalVideoDisc(dvd1);
        System.out.println("After remove: " + cart.totalCost());
        cart.printCart();

        cart.sortByTitle();

        System.out.println("After sort:");
        cart.printCart();
    }
}