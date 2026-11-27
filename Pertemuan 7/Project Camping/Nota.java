public class Nota {

    public static void cetakRingkasanReferensi(String header, TransaksiCamping t) {
        System.out.println("\n[" + header + "]");
        System.out.println("Penyewa : " + t.getPenyewa().getNamaPenyewa());
        for (int i = 0; i < t.getJumlahJenis(); i++) {
            System.out.println("Alat " + (i + 1) + "  : " + t.getBarang(i).getNamaBarang());
        }
    }

    public void cetakNota(TransaksiCamping t, int subtotal, int diskon, int denda, int totalBayar) {
        char statusMember = (t.getPenyewa().getMember() == 1) ? 'Y' : 'T';
        System.out.println("\n=========================================");
        System.out.println("              NOTA TRANSAKSI             ");
        System.out.println("=========================================");
        System.out.printf("Nama penyewa  : %s\n", t.getPenyewa().getNamaPenyewa());
        System.out.printf("Member (Y/T)  : %c\n", statusMember);
        System.out.println("Daftar alat   :");
        for (int i = 0; i < t.getJumlahJenis(); i++) {
            System.out.printf("  %d. %-20s x %d unit\n", i + 1, t.getBarang(i).getNamaBarang(), t.getJumlah(i));
        }
        System.out.printf("Total unit    : %d unit\n", t.getTotalUnit());
        System.out.printf("Lama sewa     : %d hari (%s)\n", t.getLamaSewa(), t.getKategoriSewa());
        System.out.printf("Terlambat     : %d hari\n", t.getTerlambat());
        System.out.println("-----------------------------------------");
        System.out.printf("Subtotal      : Rp %d\n", subtotal);
        System.out.printf("Diskon        : Rp %d\n", diskon);
        System.out.printf("Denda         : Rp %d\n", denda);
        System.out.printf("Total Bayar   : Rp %d\n", totalBayar);
        System.out.println("=========================================");
        // Mengakses static method dari class TransaksiCamping (Static Space di Heap)
        System.out.println("Total Transaksi Tercatat (Static): " + TransaksiCamping.getTotalTransaksi());
        System.out.println(" Terima Kasih Telah Menyewa Alat Camping!");
    }
}
