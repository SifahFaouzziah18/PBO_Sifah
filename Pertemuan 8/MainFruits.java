import java.util.Scanner;

class Fruits {
    String warna;

    Fruits(String warna) {
        this.warna = warna;
    }

    void tampilkanWarna() {
        System.out.println("Warna buah: " + warna);
    }
}

class TropicalFruit extends Fruits {
    TropicalFruit(String warna) {
        super(warna);
    }

    void jenisBuah() {
        System.out.println("Jenis: Buah Tropis");
    }
}

class Mango extends TropicalFruit {
    Mango(String warna) {
        super(warna);
    }

    void rasa() {
        System.out.println("Rasa: Manis");
    }
}

class Strawberry extends Fruits {
    Strawberry(String warna) {
        super(warna);
    }

    void jenisBuah() {
        System.out.println("Jenis: Buah Berry");
    }

    void rasa() {
        System.out.println("Rasa: Manis dan sedikit asam");
    }
}

public class MainFruits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("           INPUT BUAH           ");
        System.out.println("================================");

        System.out.println("\n--- INPUT MANGGA ---");
        System.out.print("Masukkan warna mangga: ");
        String warnaM = input.nextLine();

        System.out.println("\n--- INPUT STRAWBERRY ---");
        System.out.print("Masukkan warna strawberry: ");
        String warnaS = input.nextLine();

        Mango m = new Mango(warnaM);
        Strawberry s = new Strawberry(warnaS);

        System.out.println("\n================================");
        System.out.println("            DATA BUAH           ");
        System.out.println("================================");

        System.out.println("\n--- MANGGA ---");
        m.tampilkanWarna();
        m.jenisBuah();
        m.rasa();

        System.out.println("\n--- STRAWBERRY ---");
        s.tampilkanWarna();
        s.jenisBuah();
        s.rasa();

        input.close();
    }
}
