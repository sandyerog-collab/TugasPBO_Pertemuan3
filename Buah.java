
package praktikum3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Buah {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Jumlah mangga dibeli: ");
        int mangga = Integer.parseInt(br.readLine());
        System.out.print("Jumlah jambu dibeli: ");
        int jambu = Integer.parseInt(br.readLine());

        int dibagikanPerTetangga = 30;
        int jumlahTetangga = 4;
        int manggaBusuk = 15;

        int totalJambuDibagikan = dibagikanPerTetangga * jumlahTetangga;
        int totalBuah = mangga + jambu - manggaBusuk;

        System.out.println("\n--- Hasil Perhitungan ---");
        System.out.println("Total jambu dibagikan: " + totalJambuDibagikan);
        System.out.println("Total buah setelah dikurangi mangga busuk: " + totalBuah);

    }
}
