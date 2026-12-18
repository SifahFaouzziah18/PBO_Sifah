package Soal_1_Suara_Hewan;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("1. Kucing");
            System.out.println("2. Anjing");
            System.out.print("Masukkan pilihan : ");

            int pilih = input.nextInt();

            Hewan hewan;

            if (pilih == 1) {
                hewan = new Kucing();
                System.out.println("Hewan yang dipilih : Kucing");
                System.out.println("Suara hewan : " + hewan.suara());

            } else if (pilih == 2) {
                hewan = new Anjing();
                System.out.println("Hewan yang dipilih : Anjing");
                System.out.println("Suara hewan : " + hewan.suara());

            } else {
                System.out.println("Pilihan hewan tidak tersedia.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");
        }

        input.close();
    }
}