package Pertemuan_11;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur Anda: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus memasukkan angka!");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println("Terjadi kesalahan!");
            }
        }

        sc.close();
    }
}