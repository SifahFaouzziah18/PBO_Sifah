import java.util.Scanner;

public class Tabung {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double jariJari, tinggi, luasPermukaan, volume;
        double phi = 3.14;

        System.out.print("Masukkan jari-jari tabung: ");
        jariJari = input.nextDouble();

        System.out.print("Masukkan tinggi tabung: ");
        tinggi = input.nextDouble();

        volume = phi * jariJari * jariJari * tinggi;
        luasPermukaan = 2 * phi * jariJari * (jariJari + tinggi);

        System.out.println("Volume tabung = " + volume);
        System.out.println("Luas permukaan tabung = " + luasPermukaan);

        input.close();
    }
}