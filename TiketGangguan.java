/**
 * SUBCLASS Tiket untuk laporan gangguan.
 * Sesi 5 : extends, super(), override, akses atribut protected, instanceof
 */
public class TiketGangguan extends Tiket {

    public TiketGangguan(Pelanggan pelanggan, String deskripsi) {
        super(pelanggan, deskripsi, tentukanPrioritas(pelanggan));
    }

    // Pelanggan bisnis otomatis prioritas tinggi
    private static int tentukanPrioritas(Pelanggan p) {
        if (p.getPaket() instanceof PaketBisnis) {
            return 1;
        }
        return 2;
    }

    @Override
    public String getJenis() {
        return "Gangguan";
    }

    @Override
    public int getEstimasiJam() {
        if (prioritas == 1) { // atribut protected dari superclass
            return 4;
        }
        return 12;
    }
}
