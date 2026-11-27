public class TransaksiCamping {
    protected int dendaPerHari = 10000;
    private static int totalTransaksi = 0;
    private static final int MAKS_JENIS = 4; // maksimal jenis alat dalam satu transaksi

    private Penyewa penyewa;
    private Barang[] daftarBarang = new Barang[MAKS_JENIS];
    private int[] daftarJumlah = new int[MAKS_JENIS]; // jumlah unit tiap jenis alat
    private int jumlahJenis = 0;
    private int lamaSewa, terlambat;

    public TransaksiCamping() { this(new Penyewa()); }
    public TransaksiCamping(Penyewa penyewa) {
        this.penyewa = penyewa;
        totalTransaksi++;
    }

    public static int hitungDendaRekursif(int hariTerlambat, int jmlBarang, int tarifDenda) {
        if (hariTerlambat <= 0) {
            return 0;
        }
        return (jmlBarang * tarifDenda) + hitungDendaRekursif(hariTerlambat - 1, jmlBarang, tarifDenda);
    }

    public static int getTotalTransaksi() { return totalTransaksi; }

    // Menambah satu jenis alat ke transaksi; false jika ditolak (penuh / jumlah < 1 / jenis sudah dipilih)
    public boolean tambahBarang(Barang barang, int jumlah) {
        if (jumlahJenis >= MAKS_JENIS || jumlah < 1 || sudahDipilih(barang.getPilihan())) {
            return false;
        }
        daftarBarang[jumlahJenis] = barang;
        daftarJumlah[jumlahJenis] = jumlah;
        jumlahJenis++;
        return true;
    }

    public boolean sudahDipilih(int pilihan) {
        for (int i = 0; i < jumlahJenis; i++) {
            if (daftarBarang[i].getPilihan() == pilihan) {
                return true;
            }
        }
        return false;
    }

    public void setLamaSewa(int lamaSewa) { this.lamaSewa = lamaSewa; }
    public void setTerlambat(int terlambat) { this.terlambat = Math.abs(terlambat); }
    public Penyewa getPenyewa() { return penyewa; }
    public Barang getBarang(int index) { return daftarBarang[index]; }
    public int getJumlah(int index) { return daftarJumlah[index]; }
    public int getJumlahJenis() { return jumlahJenis; }
    public int getLamaSewa() { return lamaSewa; }
    public int getTerlambat() { return terlambat; }

    // total semua unit dari semua jenis alat
    public int getTotalUnit() {
        int total = 0;
        for (int i = 0; i < jumlahJenis; i++) {
            total += daftarJumlah[i];
        }
        return total;
    }

    public String getKategoriSewa() {
        if (lamaSewa <= 1) return "Harian";
        else if (lamaSewa <= 3) return "Singkat";
        else return "Panjang";
    }

    public int hitungSubtotal() {
        int subtotal = 0;
        for (int i = 0; i < jumlahJenis; i++) {
            subtotal += daftarBarang[i].getHargaBarang() * daftarJumlah[i] * lamaSewa;
        }
        return subtotal;
    }

    public int hitungDiskon(int subtotal) {
        int persen = (lamaSewa > 3) ? 10 : (subtotal >= 200000 ? 5 : 0);
        if (penyewa.getMember() == 1 && subtotal > 0) persen += 2;
        return subtotal * persen / 100;
    }

    public int hitungDenda() { return hitungDendaRekursif(terlambat, getTotalUnit(), dendaPerHari); }
    public int hitungTotalBayar(int subtotal, int diskon, int denda) { return (subtotal - diskon) + denda; }
}
