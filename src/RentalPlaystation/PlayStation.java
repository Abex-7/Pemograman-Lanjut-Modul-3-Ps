package RentalPlaystation;

/**
 * Kelas PlayStation merepresentasikan data konsol PlayStation yang bisa disewa.
 */
public class PlayStation {
    private String nama;
    private double hargaSewaPerJam;

    /**
     * Konstruktor PlayStation.
     * @param nama Nama tipe PlayStation
     * @param hargaSewaPerJam Harga sewa per jam
     */
    public PlayStation(String nama, double hargaSewaPerJam) {
        this.nama = nama;
        this.hargaSewaPerJam = hargaSewaPerJam;
    }

    /**
     * Mendapatkan nama PlayStation.
     * @return Nama PlayStation
     */
    public String getNama() {
        return nama;
    }

    /**
     * Mendapatkan harga sewa per jam.
     * @return Harga sewa per jam
     */
    public double getHargaSewaPerJam() {
        return hargaSewaPerJam;
    }

    /**
     * Menampilkan informasi PlayStation.
     */
    public void tampilkanInfo() {
        System.out.println("Nama PS: " + nama + " | Harga per jam: Rp" + hargaSewaPerJam);
    }
}


