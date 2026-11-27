import java.util.Scanner;

public class DiskonPembelian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah pembelian: Rp");
        double pembelian = input.nextDouble();

        double diskon;

        if (pembelian >= 500000) {
            diskon = 0.20;
        } else if (pembelian >= 250000) {
            diskon = 0.10;
        } else {
            diskon = 0;
        }

        double jumlahDiskon = pembelian * diskon;
        double totalBayar = pembelian - jumlahDiskon;

        System.out.println("Diskon: Rp" + jumlahDiskon);
        System.out.println("Total yang harus dibayar: Rp" + totalBayar);

        input.close();
    }
}
