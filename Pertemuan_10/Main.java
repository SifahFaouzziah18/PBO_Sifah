package Pertemuan_10;

public class Main {
    public static void main(String[] args) {

        Hewan hewan1 = new Zebra();
        Hewan hewan2 = new Kelelawar();
        Hewan hewan3 = new Paus();

        System.out.println("=== DATA HEWAN ===");

        hewan1.bergerak();
        System.out.println("Habitat: " + hewan1.getHabitat());
        System.out.println("Makanan: " + hewan1.getMakanan());

        System.out.println();

        hewan2.bergerak();
        System.out.println("Habitat: " + hewan2.getHabitat());
        System.out.println("Makanan: " + hewan2.getMakanan());

        System.out.println();

        hewan3.bergerak();
        System.out.println("Habitat: " + hewan3.getHabitat());
        System.out.println("Makanan: " + hewan3.getMakanan());
    }
}