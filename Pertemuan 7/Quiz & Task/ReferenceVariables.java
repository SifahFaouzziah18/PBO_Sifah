class Buku {
    String judul;
    int harga;

    public Buku(String judul, int harga) {
        this.judul = judul;
        this.harga = harga;
    }
}

public class ReferenceVariables {

    public static void tampilkanBuku(Buku b) {
        System.out.println("Judul Buku: " + b.judul);
        System.out.println("Harga Buku: Rp " + b.harga);
    }

    public static void main(String[] args) {
        Buku buku1 = new Buku("Algoritma Pemrograman", 85000);
        tampilkanBuku(buku1);
    }
}
