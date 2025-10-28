package RentalPlaystation;

/**
 * Kelas untuk mencatat data penyewaan PS.
 * Sekarang mendukung fitur diskon untuk member dan durasi tertentu.
 *
 * - Diskon 10% untuk member
 * - Diskon 5% untuk sewa >= 5 jam
 *
 * @author Asharo
 * @version 1.1
 */
public class Sewa {
    private String nama;
    private int durasi;
    private PlayStation ps;
    private boolean isMember;

    public Sewa(String nama, int durasi, PlayStation ps, boolean isMember) {
        this.nama = nama;
        this.durasi = durasi;
        this.ps = ps;
        this.isMember = isMember;
    }

    /**
     * Menghitung total biaya sewa dengan mempertimbangkan diskon.
     * @return total biaya akhir setelah diskon.
     */
    public double hitungTotal() {
        double total = ps.getTarif() * durasi;
        double diskon = 0;

        if (isMember) {
            diskon = 0.10 * total; // Diskon 10% untuk member
        } else if (durasi >= 5) {
            diskon = 0.05 * total; // Diskon 5% untuk durasi >= 5 jam
        }

        return total - diskon;
    }

    /**
     * Menampilkan nota hasil penyewaan di console.
     */
    public void tampilkanNota() {
        System.out.println("\n=== NOTA PENYEWAAN ===");
        System.out.println("Nama Penyewa : " + nama);
        System.out.println("Jenis PS     : " + ps.getJenis());
        System.out.println("Durasi Sewa  : " + durasi + " jam");
        System.out.println("Tarif / Jam  : Rp" + ps.getTarif());

        if (isMember) {
            System.out.println("Status       : Member (Diskon 10%)");
        } else if (durasi >= 5) {
            System.out.println("Status       : Non-member (Diskon 5%)");
        } else {
            System.out.println("Status       : Non-member (Tanpa Diskon)");
        }

        double totalAkhir = hitungTotal();
        System.out.println("Total Bayar  : Rp" + totalAkhir);
        System.out.println("=============================\n");
    }
}
