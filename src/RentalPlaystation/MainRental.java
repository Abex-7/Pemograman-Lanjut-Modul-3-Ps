package RentalPlaystation;

import java.util.Scanner;

/**
 * Kelas utama untuk menjalankan program rental PlayStation.
 * Sekarang sudah mendukung fitur diskon.
 *
 * @author Asharo
 * @version 1.1
 */
public class MainRental {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Rental PlayStation Ngops Der ===");
        System.out.print("Masukkan nama penyewa: ");
        String nama = input.nextLine();

        System.out.println("\nPilih jenis PS:");
        System.out.println("1. PS3 (Rp5000/jam)");
        System.out.println("2. PS4 (Rp8000/jam)");
        System.out.println("3. PS5 (Rp12000/jam)");
        System.out.print("Pilihan: ");
        int pilihan = input.nextInt();

        PlayStation ps;
        switch (pilihan) {
            case 1 -> ps = new PlayStation("PS3", 5000);
            case 2 -> ps = new PlayStation("PS4", 8000);
            case 3 -> ps = new PlayStation("PS5", 12000);
            default -> {
                System.out.println("Pilihan tidak valid, default PS3 dipilih.");
                ps = new PlayStation("PS3", 5000);
            }
        }

        System.out.print("Masukkan durasi sewa (jam): ");
        int durasi = input.nextInt();

        System.out.print("Apakah penyewa adalah member? (true/false): ");
        boolean isMember = input.nextBoolean();

        // Buat objek sewa dan tampilkan nota
        Sewa sewa = new Sewa(nama, durasi, ps, isMember);
        sewa.tampilkanNota();

        input.close();
    }
}
