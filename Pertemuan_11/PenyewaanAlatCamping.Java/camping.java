import java.util.Scanner;

public class camping{
    public static ItemSewa buatItem(int pilihan) throws InputTidakValidException {
        switch (pilihan) {
            case 1: case 2: case 3: {
                Barang b = new Barang();
                b.setPilihan(pilihan);
                return b;
            }
            case 4: return new AlatMasak("Kompor Portable", 20000, true);
            case 5: return new PaketSewa("Paket Hemat (Tenda+Carrier+Sleeping Bag)", 85000);
            default: throw new InputTidakValidException("Pilihan " + pilihan + " tidak ada di menu (1-5)!");
        }
    }
    public static int bacaInt(Scanner input, int min, int max) {
        while (true) {
            try {
                int nilai = Integer.parseInt(input.nextLine().trim());
                if (nilai < min || nilai > max)
                    throw new InputTidakValidException("Input harus antara " + min + " dan " + max + "!");
                return nilai;
            } catch (NumberFormatException e) {
                System.out.print("Input harus berupa angka bulat! Coba lagi: ");
            } catch (InputTidakValidException e) {
                System.out.print(e.getMessage() + " Coba lagi: ");
            }
        }
    }

    public static String bacaNama(Scanner input) {
        while (true) {
            try {
                String nama = input.nextLine().trim();
                if (nama.isEmpty()) throw new InputTidakValidException("Nama tidak boleh kosong!");
                return nama;
            } catch (InputTidakValidException e) {
                System.out.print(e.getMessage() + " Coba lagi: ");
            }
        }
    }

    public static void prosesTransaksi(Scanner input, Penyewa penyewa, TransaksiCamping t){
    System.out.print("Jumlah tiap barang (1-100): "); t.setJumlah(bacaInt(input, 1, 100));
    System.out.print("Lama sewa hari(hari) (1-365): "); t.setLamaSewa(bacaInt(input, 1, 365));
    System.out.print("Terlambat (hari) (0-365): "); t.setTerlambat(bacaInt(input, 0, 365));
    try {
        validasiDanHitung(t, penyewa);
    } catch (InputTidakValidException e) {
        System.out.println("Transaksi dibatalkan: " + e.getMessage());
    }
    }
    public static void validasiDanHitung(TransaksiCamping t, Penyewa penyewa) throws InputTidakValidException {
        if (t.getJumlah() < 1 || t.getLamaSewa() < 1) {
            throw new InputTidakValidException("Jumlah dan lama sewa minimal 1!");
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
        System.out.println("==============================");
        System.out.println("   PENYEWAAN ALAT CAMPING");
        System.out.println("==============================");
        try {
            System.out.print("Nama penyewa: "); String nama = bacaNama(input);
            System.out.print("Member (1=Ya, 2=Tidak): "); int pilihMember = bacaInt(input, 1, 2);

            Penyewa penyewa = new Penyewa(nama, pilihMember);
            TransaksiCamping t = new TransaksiCamping(penyewa);

            int lagi = 1;
            while (lagi == 1) {
                new Barang().tampilkanMenu();
                System.out.print("Pilih (1-5): "); int pilihan = bacaInt(input, Integer.MIN_VALUE, Integer.MAX_VALUE);
                try {
                    ItemSewa item = buatItem(pilihan); 
                    t.tambahBarang(item);
                } catch (InputTidakValidException e) {
                    System.out.println(e.getMessage());
                }
                System.out.print("Sewa barang lain? (1=Ya, 2=Tidak): "); lagi = bacaInt(input, 1, 2);
            }

            if (t.getJumlahJenisBarang() == 0) System.out.println("Tidak ada barang valid dipilih!");
            else prosesTransaksi(input, penyewa, t);
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        } finally {
            input.close(); // selalu dijalankan
            System.out.println("Terima kasih telah menggunakan layanan sewa camping.");
        }
    }
}