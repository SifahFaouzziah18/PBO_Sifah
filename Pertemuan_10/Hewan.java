package Pertemuan_10;

class Hewan {
    private String nama;
    protected String caraBergerak;
    private String habitat;
    private String makanan;

    public Hewan(String nama, String caraBergerak, String habitat, String makanan) {
        this.nama = nama;
        this.caraBergerak = caraBergerak;
        this.habitat = habitat;
        this.makanan = makanan;
    }

    public String getNama() {
        return nama;
    }

    public String getHabitat() {
        return habitat;
    }

    public String getMakanan() {
        return makanan;
    }

    public void bergerak() {
        System.out.println("Hewan memiliki cara bergerak.");
    }
}

// Child Class Zebra
class Zebra extends Hewan {

    public Zebra() {
        super("Zebra", "Berjalan", "Padang rumput dan savana", "Rumput");
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " bergerak dengan berjalan menggunakan empat kaki.");
    }
}

// Child Class Kelelawar
class Kelelawar extends Hewan {

    public Kelelawar() {
        super("Kelelawar", "Terbang", "Gua dan pepohonan", "Serangga dan buah-buahan");
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " bergerak dengan terbang menggunakan sayap.");
    }
}

// Child Class Paus
class Paus extends Hewan {

    public Paus() {
        super("Paus", "Berenang", "Lautan", "Krill dan ikan kecil");
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " bergerak dengan berenang di dalam air.");
    }
}