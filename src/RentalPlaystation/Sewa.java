package RentalPlaystation;

/**
 * Kelas Sewa menangani proses penyewaan PlayStation.
 */
public class Sewa {
    private PlayStation ps;
    private int lamaSewa;

    /**
     * Konstruktor untuk membuat objek Sewa.
     * @param ps Objek PlayStation yang disewa
     * @param lamaSewa Lama waktu sewa dalam jam
     */
    public Sewa(PlayStation ps, int lamaSewa) {
        this.ps = ps;
        this.lamaSewa = lamaSewa;
    }

    /**
     * Menghitung total biaya sewa.
     * @return Total biaya sewa
     */
    public double hitungTotal() {
        return ps.getHargaSewaPerJam() * lamaSewa;
    }

    /**
     * Menampilkan nota sewa PlayStation.
     */
    public void tampilNota() {
        System.out.println("\n=== Nota Penyewaan PlayStation ===");
        ps.tampilkanInfo();
        System.out.println("Lama sewa: " + lamaSewa + " jam");
        System.out.println("Total biaya: Rp" + hitungTotal());
    }
}


