public class CallingSequence {

    public static void validasiPembayaran() {
        System.out.println("   Masuk ke validasiPembayaran()");
        System.out.println("   Keluar dari validasiPembayaran()");
    }

    public static void prosesCheckout() {
        System.out.println("  Masuk ke prosesCheckout(), memanggil validasi");
        validasiPembayaran();
        System.out.println("  Keluar dari prosesCheckout()");
    }

    public static void main(String[] args) {
        System.out.println(" Masuk ke main(), memulai sistem belanja");
        prosesCheckout();
        System.out.println(" Keluar dari main()");
    }
}
