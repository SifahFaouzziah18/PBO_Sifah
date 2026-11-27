import java.util.Scanner;

public class camping {

    // Calling sequence)
    public static void prosesTransaksi(Scanner input, Penyewa penyewa, Nota nota) {
        // Variabel referensi di Call Stack, objek TransaksiCamping di Heap
        TransaksiCamping transaksi = new TransaksiCamping(penyewa);

        int lagi = 1;
        while (lagi == 1 && transaksi.getJumlahJenis() < 4) {
            Barang barang = new Barang(); // setiap jenis alat 1 objek Barang baru di Heap
            barang.tampilkanMenu();
            System.out.print("Pilih nomor alat camping (1-4): ");
            barang.setPilihan(input.nextInt());

            if (barang.getHargaBarang() == 0) {
                System.out.println("Pilihan tidak valid! Alat tidak ditambahkan.");
            } else if (transaksi.sudahDipilih(barang.getPilihan())) {
                System.out.println("Alat sudah dipilih sebelumnya! Alat tidak ditambahkan.");
            } else {
                System.out.print("Masukkan jumlah " + barang.getNamaBarang() + " yang disewa: ");
                int jumlah = input.nextInt();
                if (!transaksi.tambahBarang(barang, jumlah)) {
                    System.out.println("Jumlah minimal 1! Alat tidak ditambahkan.");
                }
            }

            if (transaksi.getJumlahJenis() < 4) {
                System.out.print("Ingin menyewa alat lain? (1 = Ya, 2 = Tidak): ");
                lagi = input.nextInt();
            }
        }

        if (transaksi.getJumlahJenis() == 0) {
            System.out.println("\nTidak ada alat yang dipilih! Program dihentikan.");
            return;
        }

        System.out.print("Masukkan lama sewa (dalam hari): ");
        transaksi.setLamaSewa(input.nextInt());

        System.out.print("Masukkan lama keterlambatan pengembalian (hari, 0 jika tepat waktu): ");
        transaksi.setTerlambat(input.nextInt());

        validasiDanHitung(transaksi, nota);
    }

    public static void validasiDanHitung(TransaksiCamping transaksi, Nota nota) {
        if (transaksi.getLamaSewa() < 1) {
            System.out.println("\nLama sewa minimal 1! Program dihentikan.");
            return; // Pop frame dari Call Stack
        }

        int subtotal = transaksi.hitungSubtotal();
        int diskon = transaksi.hitungDiskon(subtotal);
        int denda = transaksi.hitungDenda();
        int totalBayar = transaksi.hitungTotalBayar(subtotal, diskon, denda);

        tampilkanOutput(transaksi, nota, subtotal, diskon, denda, totalBayar);
    }

    public static void tampilkanOutput(TransaksiCamping transaksi, Nota nota, int subtotal, int diskon, int denda, int totalBayar) {
        String labelRingkasan = new String("VERIFIKASI DATA SEWA");
        Nota.cetakRingkasanReferensi(labelRingkasan, transaksi);
        nota.cetakNota(transaksi, subtotal, diskon, denda, totalBayar);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama penyewa: ");
        String nama = input.nextLine();

        System.out.print("Apakah member? (1 = Ya, 2 = Tidak): ");
        int pilihMember = input.nextInt();

        Penyewa penyewa = new Penyewa(nama, pilihMember);
        Nota nota = new Nota();

        prosesTransaksi(input, penyewa, nota);

        penyewa = null;
        nota = null;
        System.gc();

        input.close();
    }
}
