/**
 * Class Pelanggan ISP.
 * Sesi 1 : objek dengan atribut dan behaviour
 * Sesi 2 : class, variabel bertipe String, int(static), double, char, boolean
 * Sesi 3 : constructor, atribut private + getter/setter (access modifier), if-else
 * Sesi 4 : this, static (counter), passing object (Paket) sebagai parameter
 */
public class Pelanggan {

    // Sesi 4: static = milik class, dipakai bersama oleh semua object Pelanggan
    private static int jumlahPelanggan = 0;

    // Sesi 3: private = hanya bisa diakses dari dalam class ini
    private String id;           // String
    private String nama;         // String
    private char kodeWilayah;    // char    (contoh: J = Jakarta)
    private Paket paket;         // object dari class lain
    private boolean aktif;       // boolean
    private double tunggakan;    // double

    // Sesi 3 + 4: constructor, "this" membedakan atribut dan parameter
    public Pelanggan(String nama, char kodeWilayah, Paket paket) {
        jumlahPelanggan++;
        this.id = String.format("PLG-%03d", jumlahPelanggan);
        this.nama = nama;
        this.kodeWilayah = kodeWilayah;
        this.paket = paket;
        this.aktif = true;
        this.tunggakan = 0;
    }

    // Menerbitkan tagihan bulanan: tunggakan bertambah sebesar tagihan paket
    public double terbitkanTagihan() {
        double tagihan = paket.hitungTagihan(); // polymorphism: hitung sesuai jenis paket
        tunggakan += tagihan;
        return tagihan;
    }

    // Sesi 3: if-else. Mengembalikan true kalau pembayaran berhasil dicatat
    public boolean bayar(double jumlah) {
        if (jumlah <= 0) {
            return false;
        } else if (jumlah >= tunggakan) {
            tunggakan = 0;
            aktif = true; // lunas, layanan aktif kembali
            return true;
        } else {
            tunggakan -= jumlah; // bayar sebagian
            return true;
        }
    }

    public void isolir() {
        this.aktif = false;
    }

    public void aktifkan() {
        this.aktif = true;
    }

    // Sesi 4: static method, dipanggil lewat nama class: Pelanggan.getJumlahPelanggan()
    public static int getJumlahPelanggan() {
        return jumlahPelanggan;
    }

    // Getter dan setter (Sesi 3)
    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public char getKodeWilayah() {
        return kodeWilayah;
    }

    public Paket getPaket() {
        return paket;
    }

    // Sesi 4: parameter bertipe object (passing by reference)
    public void setPaket(Paket paket) {
        this.paket = paket;
    }

    public boolean isAktif() {
        return aktif;
    }

    public double getTunggakan() {
        return tunggakan;
    }

    public String getStatusLayanan() {
        if (aktif) {
            return "AKTIF";
        } else {
            return "ISOLIR";
        }
    }
}
