import java.util.Scanner;


public class camping{
    public static void prosesTransaksi(Scanner input, Penyewa penyewa, TransaksiCamping t){
    System.out.print("Jumlah tiap barang: "); t.setJumlah(input.nextInt());
    System.out.print("Lama sewa hari(hari): "); t.setLamaSewa(input.nextInt());
    System.out.print("Terlambat (hari): "); t.setTerlambat(input.nextInt());
    validasiDanHitung(t, penyewa);
    }
    public static void validasiDanHitung(TransaksiCamping t, Penyewa penyewa) {
        if (t.getJumlah() < 1 || t.getLamaSewa() < 1) { 
            System.out.println("Minimal 1! Dihentikan."); return;
        }
        int subtotal = t.hitungSubtotal(); 
        int diskon = t.hitungDiskon(subtotal);
        int denda = t.hitungDenda();
        int totalBayar = t.hitungTotalBayar(subtotal, diskon, denda);
        tampilkanOutput(t, penyewa, subtotal, diskon, denda, totalBayar);
    }
    public static void tampilkanOutput(TransaksiCamping t, Penyewa penyewa, int subtotal, int diskon, int denda, int totalBayar) {
        String label = new String("VERIFIKASI DATA SEWA"); 
        TransaksiCamping.cetakRingkasan(label, penyewa, t.getDaftarBarang());
        t.cetakNota(subtotal, diskon, denda, totalBayar);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Nama penyewa: "); String nama = input.nextLine();
        System.out.print("Member (1=Ya, 2=Tidak): "); int pilihMember = input.nextInt();

        Penyewa penyewa = new Penyewa(nama, pilihMember);
        TransaksiCamping t = new TransaksiCamping(penyewa); 

        int lagi = 1;
        while (lagi == 1) { 
            Barang barang = new Barang();
            barang.tampilkanMenu();
            System.out.print("Pilih (1-4): "); barang.setPilihan(input.nextInt());
            if (barang.getHargaBarang() != 0) t.tambahBarang(barang); //memeriksa pilihan
            else System.out.println("Pilihan tidak valid!");

            System.out.print("Sewa barang lain? (1=Ya, 2=Tidak): ");
            lagi = input.nextInt();
        }

        if (t.getJumlahJenisBarang() == 0) System.out.println("Tidak ada barang valid dipilih!");
        else prosesTransaksi(input, penyewa, t);
        input.close();
    }
}