package Pertemuan_11;
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        System.out.println("Saldo awal: Rp" + saldo);
        System.out.println("Jumlah penarikan: Rp" + jumlah);

        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");

        } else if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");

        } else {
            System.out.println("Penarikan berhasil.");
            System.out.println("Sisa saldo: Rp" + (saldo - jumlah));
        }
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}