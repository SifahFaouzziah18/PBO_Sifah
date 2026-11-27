import java.util.Scanner;

public class live {

    public static void tampilkanMenu() {
        System.out.println("SISTEM PENYEWAAN ALAT CAMPING");
        System.out.println("1. Tenda Dome 4 orang   - Rp 50.000");
        System.out.println("2. Carrier              - Rp 30.000");
        System.out.println("3. Sleeping Bag         - Rp 15.000");
        System.out.println("4. Kompor Portable      - Rp 20.000");
    }

    public static int getHargaBarang(int pilihan) {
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
                return "Tenda Dome 4 orang";
            case 2:
                return "Carrier";
            case 3:
                return "Sleeping Bag";
            case 4:
                return "Kompor Portable";
            default:
                return "Barang tidak Valid";
        }
    }

    public static double hitungSubtotal(int harga, int jumlah, int lamaSewa) {
        return (double) harga * jumlah * lamaSewa;
    }

    public static double hitungDiskon(double subtotal, int lamaSewa) {
        if (lamaSewa > 3) {
            return subtotal * 0.10;
        } else if (subtotal >= 200000) {
            return subtotal * 0.50;
        } else {
            return 0.0;
        }
    }

    public static double hitungDenda(int terlambat, int jumlah) {
        int tarifDendaPerHari = 10000;
        return (double) terlambat * tarifDendaPerHari * jumlah;
    }

    public static void cetakNota(String namaPenyewa, String namaBarang, int jumlah, int lamaSewa, int terlambat, double subtotal, double diskon, double denda, double totalBayar) {
        System.out.println("=========================================");
        System.out.println("              NOTA TRANSAKSI             ");
        System.out.println("=========================================");
        System.out.printf("Nama penyewa  : %s\n", namaPenyewa);
        System.out.printf("Nama barang   : %s\n", namaBarang);
        System.out.printf("Jumlah unit   : %d unit\n", jumlah);
        System.out.printf("Lama sewa     : %d hari\n", lamaSewa);
        System.out.printf("Terlambat     : %d hari\n", terlambat);
        System.out.println("-----------------------------------------");
        System.out.printf("Subtotal      : Rp %d\n", (long) subtotal);
        System.out.printf("Diskon        : Rp %d\n", (long) diskon);
        System.out.printf("Denda         : Rp %d\n", (long) denda);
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

            System.out.print("Masukkan lama keterlambatan pengembalian (dalam hari, ketik 0 jika tepat waktu): ");
            int terlambat = input.nextInt();

            String namaBarang = getNamaBarang(pilihan);
            double subtotal = hitungSubtotal(hargaSatu, jumlah, lamaSewa);
            double diskon = hitungDiskon(subtotal, lamaSewa);
            double denda = hitungDenda(terlambat, jumlah);
            double totalBayar = (subtotal - diskon) + denda;

            cetakNota(nama, namaBarang, jumlah, lamaSewa, terlambat, subtotal, diskon, denda, totalBayar);
        }

        input.close();
    }
}
