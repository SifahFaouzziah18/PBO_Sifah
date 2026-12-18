package Soal_2_Biaya_Parkir;

public class Kendaraan {
    String jenisKendaraan() {
        return "Kendaraan";
    }

    int tarifPerJam() {
        return 0;
    }

    int hitungBiaya(int jam) {
        return tarifPerJam() * jam;
    }
}
