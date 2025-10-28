package RentalPlaystation;

/**
 * Kelas yang merepresentasikan data PlayStation.
 * Menyimpan jenis dan tarif sewa per jam.
 *
 * @author Asharo
 * @version 1.0
 */
public class PlayStation {
    private String jenis;
    private double tarif;

    public PlayStation(String jenis, double tarif) {
        this.jenis = jenis;
        this.tarif = tarif;
    }

    public String getJenis() {
        return jenis;
    }

    public double getTarif() {
        return tarif;
    }
}



