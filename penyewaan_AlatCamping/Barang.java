class ItemSewa {
    protected String namaItem;
    protected int hargaDasar;

    public ItemSewa(String namaItem, int hargaDasar) { //construktor
        this.namaItem = namaItem;
        this.hargaDasar = hargaDasar;
    }

    public int getHargaBarang() { return hargaDasar; } 
    public String getNamaBarang() { return namaItem; }

    public String getRingkasan() { //method ringkasan menampilkan informasi barang
        return namaItem + " (Rp " + hargaDasar + ")";
    }
}


public class Barang extends ItemSewa {
    private int pilihan;

    public Barang() {
        super("Barang tidak valid", 0);
    }

    public Barang(String namaItem, int hargaDasar) {
        super(namaItem, hargaDasar);
    }

    public void setPilihan(int pilihan) { // mengatur
        this.pilihan = pilihan;
        switch (pilihan) {
            case 1: namaItem = "Tenda Dome 4 orang"; hargaDasar = 50000; break;
            case 2: namaItem = "Carrier"; hargaDasar = 30000; break;
            case 3: namaItem = "Sleeping Bag"; hargaDasar = 15000; break;
            case 4: namaItem = "Kompor Portable"; hargaDasar = 20000; break;
            default: namaItem = "Barang tidak valid"; hargaDasar = 0;
        }
    }

    @Override
    public String getRingkasan() {
        return "[Alat] " + namaItem + " - Rp " + hargaDasar;
    }

    public void tampilkanMenu() {
        System.out.println("\n1. Tenda Dome 4 orang - Rp 50.000");
        System.out.println("2. Carrier            - Rp 30.000");
        System.out.println("3. Sleeping Bag       - Rp 15.000");
        System.out.println("4. Kompor Portable    - Rp 20.000 (Alat Masak)");
        System.out.println("5. Paket Hemat        - Rp 85.000 (Tenda + Carrier + Sleeping Bag)");
    }
}

class AlatMasak extends Barang {
    private boolean pakaiGas; // atribut tambahan

    public AlatMasak(String nama, int harga, boolean pakaiGas) {
        super(nama, harga);
        this.pakaiGas = pakaiGas;
    }

    public boolean isPakaiGas() { return pakaiGas; }

    @Override
    public String getRingkasan() {
        String infoGas = pakaiGas ? "Pakai Gas" : "Non-Gas";
        return "[Alat Masak - " + infoGas + "] " + namaItem + " - Rp " + hargaDasar;
    }
}

class PaketSewa extends ItemSewa {
    public PaketSewa(String namaPaket, int hargaPaket) {
        super(namaPaket, hargaPaket);
    }

    @Override
    public String getRingkasan() {
        return "[Paket] " + namaItem + " - Rp " + hargaDasar;
    }
}