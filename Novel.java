
package praktikum3;
import java.util.Scanner;
public class Novel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah novel: ");
        int jumlah = sc.nextInt();

        System.out.print("Tebal novel (lembar): ");
        int tebal = sc.nextInt();

        int totalLembar = jumlah * tebal;
        int totalDetik = totalLembar; // 1 lembar = 1 detik

        int hari = totalDetik / 86400;
        int sisa = totalDetik % 86400;
        int jam = sisa / 3600;
        sisa = sisa % 3600;
        int menit = sisa / 60;
        int detik = sisa % 60;

        System.out.println("\n--- Waktu Pencetakan ---");
        System.out.println("Total waktu: " + hari + " hari, " + jam + " jam, " + menit + " menit, " + detik + " detik");

    }
}
