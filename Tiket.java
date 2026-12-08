/**
 * SUPERCLASS tiket layanan (gangguan, instalasi, dll).
 * Sesi 3 : constructor, access modifier (public, protected, private), constant
 * Sesi 4 : static counter, this
 * Sesi 5 : superclass dengan atribut protected
 */
public class Tiket {

    public static final String OPEN = "OPEN";
    public static final String PROGRESS = "PROGRESS";
    public static final String CLOSED = "CLOSED";

    private static int jumlahTiket = 0; // Sesi 4: static, hanya bisa diubah dari class ini

    // Sesi 5: protected supaya subclass bisa membaca langsung
    protected String id;
    protected Pelanggan pelanggan;
    protected String deskripsi;
    protected String status;
    protected int prioritas; // 1 = tinggi, 2 = sedang, 3 = normal

    public Tiket(Pelanggan pelanggan, String deskripsi, int prioritas) {
        jumlahTiket++;
        this.id = String.format("TKT-%03d", jumlahTiket);
        this.pelanggan = pelanggan;
        this.deskripsi = deskripsi;
        this.prioritas = prioritas;
        this.status = OPEN;
    }

    // Sesi 3: switch-case untuk validasi status
    public boolean updateStatus(int pilihan) {
        switch (pilihan) {
            case 1:
                status = OPEN;
                return true;
            case 2:
                status = PROGRESS;
                return true;
            case 3:
                status = CLOSED;
                return true;
            default:
                return false;
        }
    }

    // Akan di-override subclass
    public String getJenis() {
        return "Umum";
    }

    public int getEstimasiJam() {
        return 24;
    }

    public String getLabelPrioritas() {
        switch (prioritas) {
            case 1:
                return "TINGGI";
            case 2:
                return "SEDANG";
            default:
                return "NORMAL";
        }
    }

    public static int getJumlahTiket() {
        return jumlahTiket;
    }

    public String getId() {
        return id;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getStatus() {
        return status;
    }

    public int getPrioritas() {
        return prioritas;
    }
}
