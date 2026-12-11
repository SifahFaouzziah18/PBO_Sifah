package Pertemuan_11;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = input.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = input.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);

                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa bilangan bulat!");
                input.nextLine();

            } catch (ArithmeticException e) {
                System.out.println("Error: Bilangan tidak boleh dibagi dengan 0!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        input.close();
    }
}