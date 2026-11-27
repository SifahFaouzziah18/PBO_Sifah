public class TransaksiCamping {
    private Barang barang;
    private Penyewa penyewa;
    private int jumlah;
    private int lamaSewa;
    private int terlambat;
    private int dendaPerHari = 10000; // denda per hari

    // constructor
    public TransaksiCamping() {
        barang = new Barang();
        penyewa = new Penyewa();
        jumlah = 0;
        lamaSewa = 0;
        terlambat = 0;
    }

    public TransaksiCamping(Barang barang, Penyewa penyewa) {
        this.barang = barang;
        this.penyewa = penyewa;
        jumlah = 0;
        lamaSewa = 0;
        terlambat = 0;
    }

    public void setBarang(Barang barang) {
        this.barang = barang;
    }

    public void setPenyewa(Penyewa penyewa) {
        this.penyewa = penyewa;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public void setLamaSewa(int lamaSewa) {
        this.lamaSewa = lamaSewa;
    }

    public void setTerlambat(int terlambat) {
        // kalau diisi minus jadi positif
        this.terlambat = Math.abs(terlambat);
    }

    public Barang getBarang() {
        return barang;
    }

    public Penyewa getPenyewa() {
        return penyewa;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getLamaSewa() {
        return lamaSewa;
    }

    public int getTerlambat() {
        return terlambat;
    }

    // kategori lama sewa
    public String getKategoriSewa() {
        if (lamaSewa <= 1) {
            return "Harian";
        } else if (lamaSewa <= 3) {
            return "Singkat";
        } else {
            return "Panjang";
        }
    }

    public int hitungSubtotal() {
        return barang.getHargaBarang() * jumlah * lamaSewa;
    }

    // diskon dalam persen
    public int hitungDiskon(int subtotal) {
        int persen = 0;
        if (lamaSewa > 3) {
            persen = 10;
        } else if (subtotal >= 200000) {
            persen = 5;
        }

        // tambahan diskon untuk member
        if (penyewa.getMember() == 1 && subtotal > 0) {
            persen += 2;
        }

        return subtotal * persen / 100;
    }

    // denda = hari terlambat x denda per hari x jumlah barang
    public int hitungDenda() {
        return terlambat * dendaPerHari * jumlah;
    }

    public int hitungTotalBayar(int subtotal, int diskon, int denda) {
        return (subtotal - diskon) + denda;
    }
}
