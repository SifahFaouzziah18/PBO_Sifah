import java.util.Scanner;

class Employee {
    String nama;
    int gaji;

    Employee(String nama, int gaji) {
        this.nama = nama;
        this.gaji = gaji;
    }

    void tampilkanData() {
        System.out.println("Nama : " + nama);
        System.out.println("Gaji : Rp" + gaji);
    }
}

class Manager extends Employee {
    Manager(String nama, int gaji) {
        super(nama, gaji);
    }

    void mengelolaTim() {
        System.out.println("Tugas: Mengelola tim");
    }
}

class Programmer extends Employee {
    Programmer(String nama, int gaji) {
        super(nama, gaji);
    }

    void membuatProgram() {
        System.out.println("Tugas: Membuat program");
    }
}

class Designer extends Employee {
    Designer(String nama, int gaji) {
        super(nama, gaji);
    }

    void membuatDesain() {
        System.out.println("Tugas: Membuat desain");
    }
}

public class MainEmployee {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("         INPUT EMPLOYEE         ");
        System.out.println("================================");

        System.out.println("\n--- INPUT MANAGER ---");
        System.out.print("Nama: ");
        String namaM = input.nextLine();
        System.out.print("Gaji: ");
        int gajiM = input.nextInt();
        input.nextLine();

        System.out.println("\n--- INPUT PROGRAMMER ---");
        System.out.print("Nama: ");
        String namaP = input.nextLine();
        System.out.print("Gaji: ");
        int gajiP = input.nextInt();
        input.nextLine();

        System.out.println("\n--- INPUT DESIGNER ---");
        System.out.print("Nama: ");
        String namaD = input.nextLine();
        System.out.print("Gaji: ");
        int gajiD = input.nextInt();

        Manager m = new Manager(namaM, gajiM);
        Programmer p = new Programmer(namaP, gajiP);
        Designer d = new Designer(namaD, gajiD);

        System.out.println("\n================================");
        System.out.println("          DATA EMPLOYEE         ");
        System.out.println("================================");

        System.out.println("\n--- MANAGER ---");
        m.tampilkanData();
        m.mengelolaTim();

        System.out.println("\n--- PROGRAMMER ---");
        p.tampilkanData();
        p.membuatProgram();

        System.out.println("\n--- DESIGNER ---");
        d.tampilkanData();
        d.membuatDesain();

        input.close();
    }
}
