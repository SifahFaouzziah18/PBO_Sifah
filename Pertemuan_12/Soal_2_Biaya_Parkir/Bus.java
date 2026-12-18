package Soal_2_Biaya_Parkir;

public class Bus extends Kendaraan {
    @Override
    String jenisKendaraan() {
        return "Bus";
    }

    @Override
    int tarifPerJam() {
        return 10000;
    }

    @Override
    int hitungBiaya(int jam) {
        return tarifPerJam() * jam;
    }
}
