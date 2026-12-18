package Soal_2_Biaya_Parkir;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");

                System.out.print("Pilih jenis kendaraan : ");
                int pilih = input.nextInt();

                Kendaraan kendaraan;

                if (pilih == 1) {
                    kendaraan = new Motor();
                } else if (pilih == 2) {
                    kendaraan = new Mobil();
                } else if (pilih == 3) {
                    kendaraan = new Bus();
                } else {
                    throw new IllegalArgumentException("Pilihan tidak tersedia.");
                }

                System.out.print("Masukkan lama parkir : ");
                int jam = input.nextInt();

                if (jam <= 0) {
                    throw new IllegalArgumentException("Lama parkir harus lebih dari 0.");
                }

                int total = kendaraan.hitungBiaya(jam);

                System.out.println();
                System.out.println("===== STRUK PARKIR =====");
                System.out.println("Jenis kendaraan : " + kendaraan.jenisKendaraan());
                System.out.println("Tarif per jam : Rp" + kendaraan.tarifPerJam());
                System.out.println("Lama parkir : " + jam + " jam");
                System.out.println("Total biaya : Rp" + total);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka.");
                input.nextLine();

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());

            } finally {
                System.out.println();
                System.out.println("Proses pengecekan parkir selesai.");
            }

            System.out.println("Silakan masukkan kembali data.");
        }

        input.close();
    }
}
