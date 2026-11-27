import java.util.Scanner;

class Person {
    String nama;
    int umur;

    Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur + " tahun");
    }
}

class Student extends Person {
    Student(String nama, int umur) {
        super(nama, umur);
    }

    void belajar() {
        System.out.println("Status: Sedang belajar");
    }
}

class CollegeStudent extends Student {
    String jurusan;

    CollegeStudent(String nama, int umur, String jurusan) {
        super(nama, umur);
        this.jurusan = jurusan;
    }

    void tampilkanJurusan() {
        System.out.println("Jurusan: " + jurusan);
    }
}

class Lecturer extends Person {
    Lecturer(String nama, int umur) {
        super(nama, umur);
    }

    void mengajar() {
        System.out.println("Status: Sedang mengajar");
    }
}

public class MainPerson {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("          INPUT PERSON          ");
        System.out.println("================================");

        System.out.println("\n--- INPUT COLLEGE STUDENT ---");
        System.out.print("Nama: ");
        String namaS = input.nextLine();
        System.out.print("Umur: ");
        int umurS = input.nextInt();
        input.nextLine();
        System.out.print("Jurusan: ");
        String jurusan = input.nextLine();

        System.out.println("\n--- INPUT LECTURER ---");
        System.out.print("Nama: ");
        String namaL = input.nextLine();
        System.out.print("Umur: ");
        int umurL = input.nextInt();

        CollegeStudent s = new CollegeStudent(namaS, umurS, jurusan);
        Lecturer l = new Lecturer(namaL, umurL);

        System.out.println("\n================================");
        System.out.println("           DATA PERSON          ");
        System.out.println("================================");

        System.out.println("\n--- COLLEGE STUDENT ---");
        s.tampilkanData();
        s.belajar();
        s.tampilkanJurusan();

        System.out.println("\n--- LECTURER ---");
        l.tampilkanData();
        l.mengajar();

        input.close();
    }
}
