public class SimpleVariables {

    public static double hitungDiskonMember(double totalBelanja, int levelMember) {
        double persentaseDiskon = 0.0;

        if (levelMember == 1) {
            persentaseDiskon = 0.15; // Diskon 15%
        } else {
            persentaseDiskon = 0.05; // Diskon 5%
        }

        double nominalDiskon = totalBelanja * persentaseDiskon;
        return nominalDiskon;
    }

    public static void main(String[] args) {
        double belanja = 250000.0;
        int member = 1;

        double potongan = hitungDiskonMember(belanja, member);

        System.out.println("Total Potongan Diskon: Rp " + potongan);
    }
}
