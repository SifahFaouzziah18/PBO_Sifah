import java.util.Scanner;

public class camping {

    // hasil perhitungan disimpan ke array (parameter reference)
    static void hitungRingkasan(TransaksiCamping transaksi, int[] hasil) {
        hasil[0] = transaksi.hitungSubtotal();
        hasil[1] = transaksi.hitungDiskon(hasil[0]);
        hasil[2] = transaksi.hitungDenda();
        hasil[3] = transaksi.hitungTotalBayar(hasil[0], hasil[1], hasil[2]);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama penyewa: ");
        String nama = input.nextLine();

        System.out.print("Apakah member? (1 = Ya, 2 = Tidak): ");
        int pilihMember = input.nextInt();

        // membuat objek
        Penyewa penyewa = new Penyewa(nama, pilihMember);
        Barang barang = new Barang();
        Nota nota = new Nota();

        barang.tampilkanMenu();
        System.out.print("Pilih nomor alat camping (1-4): ");
        barang.setPilihan(input.nextInt());

        if (barang.getHargaBarang() == 0) {
            System.out.println("\nPilihan tidak valid! Program dihentikan.");
        } else {
            TransaksiCamping transaksi = new TransaksiCamping(barang, penyewa);

            System.out.print("Masukkan jumlah barang yang disewa: ");
            transaksi.setJumlah(input.nextInt());

            System.out.print("Masukkan lama sewa (dalam hari): ");
            transaksi.setLamaSewa(input.nextInt());

            System.out.print("Masukkan lama keterlambatan pengembalian (hari, 0 jika tepat waktu): ");
            transaksi.setTerlambat(input.nextInt());

            if (transaksi.getJumlah() < 1 || transaksi.getLamaSewa() < 1) {
                System.out.println("\nJumlah dan lama sewa minimal 1! Program dihentikan.");
            } else {
                int[] hasil = new int[4];
                hitungRingkasan(transaksi, hasil);

                int subtotal = hasil[0];
                int diskon = hasil[1];
                int denda = hasil[2];
                int totalBayar = hasil[3];

                nota.cetakNota(transaksi, subtotal, diskon, denda, totalBayar);
            }
        }

        input.close();
    }
}
