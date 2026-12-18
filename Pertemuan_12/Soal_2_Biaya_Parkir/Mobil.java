package Soal_2_Biaya_Parkir;

public class Mobil extends Kendaraan {
    @Override
    String jenisKendaraan() {
        return "Mobil";
    }

    @Override
    int tarifPerJam() {
        return 5000;
    }

    @Override
    int hitungBiaya(int jam) {
        return tarifPerJam() * jam;
    }
}
