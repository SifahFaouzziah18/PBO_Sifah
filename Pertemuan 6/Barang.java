public class Barang {
    private int pilihan;

    // constructor
    public Barang() {
        pilihan = 0;
    }

    public Barang(int pilihan) {
        this.pilihan = pilihan;
    }

    // setter dan getter
    public void setPilihan(int pilihan) {
        this.pilihan = pilihan;
    }

    public int getPilihan() {
        return pilihan;
    }

    public void tampilkanMenu() {
        System.out.println("SISTEM PENYEWAAN ALAT CAMPING");
        System.out.println("1. Tenda Dome 4 orang   - Rp 50.000");
        System.out.println("2. Carrier              - Rp 30.000");
        System.out.println("3. Sleeping Bag         - Rp 15.000");
        System.out.println("4. Kompor Portable      - Rp 20.000");
    }

    public int getHargaBarang() {
        switch (pilihan) {
            case 1:
                return 50000;
            case 2:
                return 30000;
            case 3:
                return 15000;
            case 4:
                return 20000;
            default:
                return 0;
        }
    }

    public String getNamaBarang() {
        String nama;
        switch (pilihan) {
            case 1:
                nama = "Tenda Dome 4 orang";
                break;
            case 2:
                nama = "Carrier";
                break;
            case 3:
                nama = "Sleeping Bag";
                break;
            case 4:
                nama = "Kompor Portable";
                break;
            default:
                nama = "Barang tidak valid";
        }
        return nama;
    }
}
