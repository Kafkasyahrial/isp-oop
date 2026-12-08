/**
 * SUBCLASS Tiket untuk pemasangan baru atau pindah alamat.
 * Sesi 5 : extends, super(), override, atribut tambahan khusus subclass
 */
public class TiketInstalasi extends Tiket {

    private String jadwalKunjungan; // atribut khusus instalasi

    public TiketInstalasi(Pelanggan pelanggan, String deskripsi, String jadwalKunjungan) {
        super(pelanggan, deskripsi, 3); // instalasi selalu prioritas normal
        this.jadwalKunjungan = jadwalKunjungan;
    }

    public String getJadwalKunjungan() {
        return jadwalKunjungan;
    }

    @Override
    public String getJenis() {
        return "Instalasi";
    }

    @Override
    public int getEstimasiJam() {
        return 72;
    }
}
