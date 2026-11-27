import java.util.Scanner;

public class SistemPenyewaanCamping {

    // Fungsi VOID (buat nampilin menu)
    public static void tampilkanMenu() {
        System.out.println("=========================================");
        System.out.println("      SISTEM PENYEWAAN ALAT CAMPING      ");
        System.out.println("=========================================");
        System.out.println("1. Tenda Dome (4 Orang)  - Rp 50.000/hari");
        System.out.println("2. Carrier 60L           - Rp 30.000/hari");
        System.out.println("3. Sleeping Bag          - Rp 15.000/hari");
        System.out.println("4. Kompor Portable       - Rp 20.000/hari");
        System.out.println("=========================================");
    }

    public static int getHargaBarang(int pilihan) {
        //Percabangan pake SWITCH CASE
        switch (pilihan) {
            case 1:
                return 50000;
            case 2:
                return 30000;
            case 3:
                return 15000;
            case 4:
                return 20000;
            default:
                return 0;
        }
    }

    public static String getNamaBarang(int pilihan) {
        switch (pilihan) {
            case 1:
                return "Tenda Dome (4 Orang)";
            case 2:
                return "Carrier 60L";
            case 3:
                return "Sleeping Bag";
            case 4:
                return "Kompor Portable";
            default:
                return "Barang Tidak Valid";
        }
    }

    // buat ngitung subtotal sewa
    public static double hitungSubtotal(int harga, int jumlah, int lamaSewa) {
        return (double) harga * jumlah * lamaSewa;
    }

    // buat logika hitung diskon
    public static double hitungDiskon(double subtotal, int lamaSewa) {
        if (lamaSewa > 3) {
            return subtotal * 0.10; // Diskon 10% kalo nyewa lebih dari 3 hari
        } else if (subtotal >= 200000) {
            return subtotal * 0.05; // Diskon 5% kalo total belanjaan diatas 200rb
        } else {
            return 0.0;
        }
    }

    public static void cetakNota(String namaPenyewa, String namaBarang, int jumlah, int lamaSewa, double subtotal, double diskon, double totalBayar) {
        System.out.println("=========================================");
        System.out.println("              NOTA TRANSAKSI             ");
        System.out.println("=========================================");
        System.out.printf("Nama penyewa  : %s\n", namaPenyewa);
        System.out.printf("Nama barang   : %s\n", namaBarang);
        System.out.printf("Jumlah unit   : %d unit\n", jumlah);
        System.out.printf("Lama sewa     : %d hari\n", lamaSewa);
        System.out.println("-----------------------------------------");
        System.out.printf("Subtotal      : Rp %d\n", (long) subtotal);
        System.out.printf("Diskon        : Rp %d\n", (long) diskon);
        System.out.printf("Total Bayar   : Rp %d\n", (long) totalBayar);
        System.out.println("=========================================");
        System.out.println(" Terima Kasih Telah Menyewa Alat Camping!");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama penyewa: ");
        String nama = input.nextLine();

        tampilkanMenu();

        System.out.print("Pilih nomor alat camping (1-4): ");
        int pilihan = input.nextInt();

        int hargaSatu = getHargaBarang(pilihan);
        if (hargaSatu == 0) {
            System.out.println("\nPilihan tidak valid! Program dihentikan.");
        } else {
            System.out.print("Masukkan jumlah barang yang disewa: ");
            int jumlah = input.nextInt();

            System.out.print("Masukkan lama sewa (dalam hari): ");
            int lamaSewa = input.nextInt();

            String namaBarang = getNamaBarang(pilihan);
            double subtotal = hitungSubtotal(hargaSatu, jumlah, lamaSewa);
            double diskon = hitungDiskon(subtotal, lamaSewa);
            double totalBayar = subtotal - diskon;

            cetakNota(nama, namaBarang, jumlah, lamaSewa, subtotal, diskon, totalBayar);
        }

        input.close();
    }
}
