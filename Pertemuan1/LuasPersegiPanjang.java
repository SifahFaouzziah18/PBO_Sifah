import java.util.Scanner;

public class LuasPersegiPanjang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Panjang = ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan Lebar = ");
        double lebar = input.nextDouble();

        double luas = panjang * lebar;

        System.out.println("Panjang = " + panjang);
        System.out.println("Lebar = " + lebar);
        System.out.println("Luas Persegi Panjang = " + luas);

        input.close();
    }
}