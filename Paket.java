/**
 * SUPERCLASS paket internet.
 * Sesi 1 : objek punya atribut (nama, kecepatan, harga) dan behaviour (hitungTagihan)
 * Sesi 2 : class, atribut dengan berbagai tipe data (String, int, double)
 * Sesi 3 : constructor dengan parameter
 * Sesi 5 : superclass; atribut protected supaya bisa dipakai subclass
 */
public class Paket {

    // Sesi 5: protected = bisa diakses subclass (dan package yang sama)
    protected String nama;
    protected int kecepatanMbps;
    protected double hargaDasar;

    // Sesi 3 + Sesi 4: constructor dengan parameter, "this" membedakan atribut dan parameter
    public Paket(String nama, int kecepatanMbps, double hargaDasar) {
        this.nama = nama;
        this.kecepatanMbps = kecepatanMbps;
        this.hargaDasar = hargaDasar;
    }

    // Behaviour: tagihan per bulan (nanti di-override oleh subclass)
    public double hitungTagihan() {
        return hargaDasar;
    }

    // Sesi 3: getter dan setter
    public String getNama() {
        return nama;
    }

    public int getKecepatanMbps() {
        return kecepatanMbps;
    }

    public double getHargaDasar() {
        return hargaDasar;
    }

    public void setHargaDasar(double hargaDasar) {
        this.hargaDasar = hargaDasar;
    }

    public String getJenis() {
        return "Umum";
    }

    public String getInfo() {
        return nama + " (" + kecepatanMbps + " Mbps)";
    }
}
