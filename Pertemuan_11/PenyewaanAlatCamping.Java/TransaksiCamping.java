import java.util.ArrayList;

interface DiskonMember { int hitungPotongan(int subtotal); }

class InputTidakValidException extends Exception {
    public InputTidakValidException(String pesan) { super(pesan); }
}

class Penyewa {
    private String nama;
    private int member;
    public Penyewa(String nama, int member) { this.nama = nama; this.member = member; }
    public String getNama() { return nama; }
    public int getMember() { return member; }
}

public class TransaksiCamping implements DiskonMember {
    protected int dendaPerHari = 10000;
    private static int totalTransaksi = 0;
    // berisi Barang, AlatMasak, PaketSewa (polymorphism)
    private ArrayList<ItemSewa> daftarBarang = new ArrayList<>();
    private Penyewa penyewa;
    private int jumlah, lamaSewa, terlambat;

    public TransaksiCamping(Penyewa penyewa) {
        this.penyewa = penyewa; totalTransaksi++;
    }
    public static int getTotalTransaksi() { return totalTransaksi; }
    public static int hitungDendaStatis(int hari, int jml, int tarif) { return hari * jml * tarif; }

    public void tambahBarang(ItemSewa b) { daftarBarang.add(b); }
    public int getJumlahJenisBarang() { return daftarBarang.size(); }

    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    public void setLamaSewa(int lamaSewa) { this.lamaSewa = lamaSewa; }
    public void setTerlambat(int terlambat) { this.terlambat = Math.abs(terlambat); }
    public int getJumlah() { return jumlah; }
    public int getLamaSewa() { return lamaSewa; }

    public String getKategoriSewa() {
        if (lamaSewa <= 1) return "Harian";
        else if (lamaSewa <= 3) return "Singkat";
        else return "Panjang";
    }

    public int getTotalHargaItem() {
        int totalHarga = 0;
        for (ItemSewa b : daftarBarang) totalHarga += b.getHargaBarang();
        return totalHarga;
    }

    public int hitungSubtotal() { return getTotalHargaItem() * jumlah * lamaSewa; }

    @Override
    public int hitungPotongan(int subtotal) {
        int persen = (lamaSewa > 3) ? 10 : (subtotal >= 200000 ? 5 : 0);
        if (penyewa.getMember() == 1 && subtotal > 0) persen += 2;
        return subtotal * persen / 100;
    }
    public int hitungDiskon(int subtotal) { return hitungPotongan(subtotal); }
    public int hitungDenda() { return hitungDendaStatis(terlambat, jumlah * getJumlahJenisBarang(), dendaPerHari); }
    public int hitungTotalBayar(int subtotal, int diskon, int denda) { return (subtotal - diskon) + denda; }

    public static void cetakRingkasan(String header, Penyewa p, ArrayList<ItemSewa> list) {
        System.out.println("\n[" + header + "] Penyewa: " + p.getNama());
        for (ItemSewa b : list) System.out.println(" - " + b.getRingkasan());
    }

    public void cetakNota(int subtotal, int diskon, int denda, int totalBayar) {
        char status = (penyewa.getMember() == 1) ? 'Y' : 'T';
        System.out.println("\n=== NOTA TRANSAKSI ===");
        System.out.printf("Nama penyewa : %s\n", penyewa.getNama());
        System.out.printf("Member (Y/T) : %c\n", status);
        System.out.printf("Jenis barang : %d macam\n", getJumlahJenisBarang());
        System.out.printf("Jumlah/jenis : %d unit\n", jumlah);
        System.out.printf("Lama sewa    : %d hari (%s)\n", lamaSewa, getKategoriSewa());
        System.out.printf("Terlambat    : %d hari\n", terlambat);
        System.out.printf("Subtotal     : Rp %d\n", subtotal);
        System.out.printf("Diskon       : Rp %d\n", diskon);
        System.out.printf("Denda        : Rp %d\n", denda);
        System.out.printf("Total Bayar  : Rp %d\n", totalBayar);
        System.out.println("Total Transaksi (Static): " + getTotalTransaksi());
    }
    public ArrayList<ItemSewa> getDaftarBarang() { return daftarBarang; }
}