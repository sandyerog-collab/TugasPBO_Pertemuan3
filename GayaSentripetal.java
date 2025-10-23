
package praktikum3;
import java.util.Scanner;
public class GayaSentripetal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       System.out.print("Massa (kg): ");
        double m = sc.nextDouble();
        System.out.print("Kecepatan (m/s): ");
        double v = sc.nextDouble();
        System.out.print("Jari-jari (m): ");
        double r = sc.nextDouble();

        double Fc = (m * v * v) / r;
        System.out.println("Gaya Sentripetal: " + Fc + " Newton");
    }
}
