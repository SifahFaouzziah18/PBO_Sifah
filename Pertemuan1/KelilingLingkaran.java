import java.util.Scanner;

public class KelilingLingkaran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Jari-jari = ");
        double jariJari = input.nextDouble();

        double keliling = 2 * Math.PI * jariJari;

        System.out.println("Jari-jari = " + jariJari);
        System.out.println("Keliling Lingkaran = " + keliling);

        input.close();
    }
}