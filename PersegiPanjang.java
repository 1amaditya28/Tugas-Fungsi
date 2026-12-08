import java.util.Scanner;

public class PersegiPanjang {

    public static double hitungLuas(double panjang, double lebar) {
        return panjang * lebar;
    }

    public static double hitungKeliling(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Hitung Luas & Keliling Persegi Panjang ===");
        System.out.print("Masukkan panjang: ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar: ");
        double lebar = input.nextDouble();

        // Memanggil method dan menampilkan hasilnya
        double luas = hitungLuas(panjang, lebar);
        double keliling = hitungKeliling(panjang, lebar);

        System.out.println("\nHasil Perhitungan:");
        System.out.println("Luas Persegi Panjang     : " + luas);
        System.out.println("Keliling Persegi Panjang : " + keliling);

        input.close();
    }
}