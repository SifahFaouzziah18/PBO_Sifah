    public static int getHargaBarang(int pilihan) {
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

    public static String getNamaBarang(int pilihan) {
        switch (pilihan) {
            case 1:
                return "Tenda Dome 4 orang";
            case 2:
                return "Carrier";
            case 3:
                return "Sleeping Bag";
            case 4:
                return "Kompor Portable";
            default:
                return "Barang tidak Valid";
        }
    }

    public static double hitungSubtotal(int harga, int jumlah, int lamaSewa) {
        return (double) harga * jumlah * lamaSewa;
    }

    public static double hitungDiskon(double subtotal, int lamaSewa) {
        if (lamaSewa > 3) {
            return subtotal * 0.10;
        } else if (subtotal > 200000) {
            return subtotal * 0.50;
        } else {
            return 0.0;
        }
    }

    int hargaSatu = getHargaBarang(pilihan);
    if (hargaSatu == 0) {
        System.out.println("\nPilihan tidak valid! Program dihentikan.");
    } else {
