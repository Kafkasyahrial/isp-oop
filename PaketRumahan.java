/**
 * SUBCLASS dari Paket untuk pelanggan rumahan.
 * Sesi 5 : extends, super(), override method
 * Sesi 4 : this(...) untuk memanggil constructor lain di class yang sama
 */
public class PaketRumahan extends Paket {

    private double diskonPersen; // promo, 0 sampai 100

    // Constructor lengkap
    public PaketRumahan(String nama, int kecepatanMbps, double hargaDasar, double diskonPersen) {
        super(nama, kecepatanMbps, hargaDasar); // Sesi 5: panggil constructor superclass
        this.diskonPersen = diskonPersen;
    }

    // Sesi 4: this(...) memanggil constructor di atas, diskon default 0
    public PaketRumahan(String nama, int kecepatanMbps, double hargaDasar) {
        this(nama, kecepatanMbps, hargaDasar, 0);
    }

    // Override: tagihan rumahan = harga dasar dikurangi diskon
    @Override
    public double hitungTagihan() {
        return super.hitungTagihan() * (1 - diskonPersen / 100.0);
    }

    @Override
    public String getJenis() {
        return "Rumahan";
    }

    @Override
    public String getInfo() {
        if (diskonPersen > 0) {
            return super.getInfo() + " - diskon " + (int) diskonPersen + "%";
        }
        return super.getInfo();
    }
}
