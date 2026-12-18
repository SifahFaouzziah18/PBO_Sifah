package Soal_2_Biaya_Parkir;

public class Motor extends Kendaraan {
    @Override
    String jenisKendaraan() {
        return "Motor";
    }

    @Override
    int tarifPerJam() {
        return 2000;
    }

    @Override
    int hitungBiaya(int jam) {
        return tarifPerJam() * jam;
    }
}
