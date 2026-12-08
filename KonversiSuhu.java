import java.util.Scanner;

public class KonversiSuhu {

    public static double keFahrenheit(double celcius) {
        return (celcius * 9.0 / 5.0) + 32;
    }

    public static double keKelvin(double celcius) {
        return celcius + 273.15;
    }

    public static double keReamur(double celcius) {
        return celcius * 4.0 / 5.0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Konversi Suhu ===");
        System.out.print("Masukkan suhu dalam Celcius: ");
        double celcius = input.nextDouble();

        System.out.println("\nHasil Konversi:");
        System.out.println("Fahrenheit : " + keFahrenheit(celcius) + " °F");
        System.out.println("Kelvin     : " + keKelvin(celcius) + " K");
        System.out.println("Reamur     : " + keReamur(celcius) + " °R");

        input.close();
    }
}