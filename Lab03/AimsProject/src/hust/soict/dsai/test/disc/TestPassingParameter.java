package hust.soict.dsai.test.disc;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class TestPassingParameter {

    public static void swap(Object o1, Object o2) {
        Object temp = o1;
        o1 = o2;
        o2 = temp;
    }
    public static void changeTitle(DigitalVideoDisc dvd, String title) {
        dvd = new DigitalVideoDisc(title); 
    }

    public static void main(String[] args) {

        DigitalVideoDisc jungleDVD = new DigitalVideoDisc("Jungle");
        DigitalVideoDisc cinderellaDVD = new DigitalVideoDisc("Cinderella");

        System.out.println("Before swap:");
        System.out.println("Jungle DVD: " + jungleDVD.getTitle());
        System.out.println("Cinderella DVD: " + cinderellaDVD.getTitle());

        swap(jungleDVD, cinderellaDVD);

        System.out.println("\nAfter swap:");
        System.out.println("Jungle DVD: " + jungleDVD.getTitle());
        System.out.println("Cinderella DVD: " + cinderellaDVD.getTitle()); 

        changeTitle(jungleDVD, "New Jungle");

        System.out.println("\nAfter changeTitle:");
        System.out.println("Jungle DVD: " + jungleDVD.getTitle());
    }
}