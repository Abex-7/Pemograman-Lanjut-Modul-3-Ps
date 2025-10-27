package RentalPlaystation;
import java.util.ArrayList;
import java.util.Scanner;

import java.util.Scanner;

/**
 * Kelas utama untuk menjalankan program Rental PlayStation.
 */
public class MainRental {
    /**
     * Metode utama (entry point program).
     * @param args Argumen baris perintah
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Rental PlayStation ===");
        System.out.print("Masukkan nama pelanggan: ");
        String nama = input.nextLine();

        System.out.println("Pilih tipe PlayStation:");
        System.out.println("1. PS 4 - Rp5000/jam");
        System.out.println("2. PS 5 - Rp10000/jam");
        System.out.print("Pilihan: ");
        int pilihan = input.nextInt();

        PlayStation ps;
        if (pilihan == 1) {
            ps = new PlayStation("PS 4", 5000);
        } else {
            ps = new PlayStation("PS 5", 10000);
        }

        System.out.print("Lama sewa (jam): ");
        int lama = input.nextInt();

        Sewa sewa = new Sewa(ps, lama);
        sewa.tampilNota();

        System.out.println("\nTerima kasih telah menggunakan layanan kami, " + nama + "!");
    }
}
