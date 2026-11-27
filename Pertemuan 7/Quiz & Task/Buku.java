import java.util.Scanner;

class Buku{
    String judul;
    String penulis;
    int tahunTerbit;

    public Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilkanInfo() {
        System.out.println("Judul Buku: " + judul);
        System.out.println("Nama Penulis: " + penulis);
        System.out.println("Tahun terbit:" + tahunTerbit);
    }

    public static void main (String[]args) {
        System.out.println("====Data Buku====");
        Buku buku1 = new Buku("Struktur data", "Sandy Pramono", 2021);
        Buku buku2 = new Buku(" Matematika Dasar", "Rina Marlina", 2022);

        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
    }
}
