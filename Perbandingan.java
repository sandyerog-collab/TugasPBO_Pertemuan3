
package praktikum3;

import java.util.Scanner;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class Perbandingan {
    public static void main(String[] args) throws IOException {
       Scanner sc = new Scanner(System.in);
        System.out.print("Input dengan Scanner (nama): ");
        String namaScanner = sc.nextLine();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Input dengan BufferedReader (umur): ");
        int umur = Integer.parseInt(br.readLine());

        System.out.println("Nama (Scanner): " + namaScanner);
        System.out.println("Umur (BufferedReader): " + umur);
    
    }
}
