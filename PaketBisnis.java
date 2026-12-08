/**
 * SUBCLASS dari Paket untuk pelanggan bisnis.
 * Sesi 5 : extends, super, override, atribut protected dari superclass
 */
public class PaketBisnis extends Paket {

    private double biayaIpPublik; // biaya tambahan IP publik per bulan

    public PaketBisnis(String nama, int kecepatanMbps, double hargaDasar, double biayaIpPublik) {
        super(nama, kecepatanMbps, hargaDasar);
        this.biayaIpPublik = biayaIpPublik;
    }

    // Override: tagihan bisnis = harga dasar + biaya IP publik
    @Override
    public double hitungTagihan() {
        return super.hitungTagihan() + biayaIpPublik;
    }

    @Override
    public String getJenis() {
        return "Bisnis";
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " + IP publik";
    }
}
