package Soal_3_Jasa_Pengiriman;

public class Pengiriman {
    protected String namaLayanan;
    protected int berat;

    public Pengiriman(String namaLayanan) {
        this.namaLayanan = namaLayanan;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public int hitungBiaya(int berat) throws Exception {
        if (berat < 1) {
            throw new Exception("Berat barang minimal 1 kg.");
        }

        if (berat > 50) {
            throw new Exception("Berat barang tidak boleh lebih dari 50 kg.");
        }

        this.berat = berat;
        return 0;
    }
}