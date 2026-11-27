public class Nota {

    public void cetakNota(TransaksiCamping transaksi, int subtotal, int diskon, int denda, int totalBayar) {
        Penyewa penyewa = transaksi.getPenyewa();
        Barang barang = transaksi.getBarang();

        char statusMember = 'T';
        if (penyewa.getMember() == 1) {
            statusMember = 'Y';
        }

        System.out.println();
        System.out.println("=========================================");
        System.out.println("              NOTA TRANSAKSI             ");
        System.out.println("=========================================");
        System.out.printf("Nama penyewa  : %s\n", penyewa.getNamaPenyewa());
        System.out.printf("Member (Y/T)  : %c\n", statusMember);
        System.out.printf("Nama barang   : %s\n", barang.getNamaBarang());
        System.out.printf("Jumlah unit   : %d unit\n", transaksi.getJumlah());
        System.out.printf("Lama sewa     : %d hari (%s)\n", transaksi.getLamaSewa(), transaksi.getKategoriSewa());
        System.out.printf("Terlambat     : %d hari\n", transaksi.getTerlambat());
        System.out.println("-----------------------------------------");
        System.out.printf("Subtotal      : Rp %d\n", subtotal);
        System.out.printf("Diskon        : Rp %d\n", diskon);
        System.out.printf("Denda         : Rp %d\n", denda);
        System.out.printf("Total Bayar   : Rp %d\n", totalBayar);
        System.out.println("=========================================");
        System.out.println(" Terima Kasih Telah Menyewa Alat Camping!");
    }
}
