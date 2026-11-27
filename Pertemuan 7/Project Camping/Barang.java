public class Barang {
    private int pilihan;

    // Constructor
    public Barang() { this(0); }
    public Barang(int pilihan) { this.pilihan = pilihan; }

    public void setPilihan(int pilihan) { this.pilihan = pilihan; } //setter
    public int getPilihan() { return pilihan; } //getter

    public void tampilkanMenu() {
        System.out.println("SISTEM PENYEWAAN ALAT CAMPING");
        System.out.println("1. Tenda Dome 4 orang   - Rp 50.000");
        System.out.println("2. Carrier              - Rp 30.000");
        System.out.println("3. Sleeping Bag         - Rp 15.000");
        System.out.println("4. Kompor Portable      - Rp 20.000");
    }

    public int getHargaBarang() {
        switch (pilihan) {
            case 1: return 50000;
            case 2: return 30000;
            case 3: return 15000;
            case 4: return 20000;
            default: return 0;
        }
    }

    public String getNamaBarang() {
        switch (pilihan) {
            case 1: return "Tenda Dome 4 orang";
            case 2: return "Carrier";
            case 3: return "Sleeping Bag";
            case 4: return "Kompor Portable";
            default: return "Barang tidak valid";
        }
    }
}
