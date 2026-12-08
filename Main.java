import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

/**
 * Aplikasi Manajemen Pelanggan dan Tiket ISP (console).
 * Tugas 1 Individu - Pemrograman Berorientasi Objek (Sesi 1 sampai 5)
 */
public class Main {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();
    static ArrayList<Tiket> daftarTiket = new ArrayList<>(); // menampung semua jenis Tiket

    // Katalog paket: array bertipe Paket berisi object subclass (polymorphism, Sesi 5)
    static Paket[] katalogPaket = {
        new PaketRumahan("Home 10 Mbps", 10, 200000, 10),
        new PaketRumahan("Home 20 Mbps", 20, 300000),
        new PaketBisnis("Bisnis 50 Mbps", 50, 750000, 150000),
        new PaketBisnis("Bisnis 100 Mbps", 100, 1400000, 150000)
    };

    public static void main(String[] args) {
        isiDataAwal();
        boolean jalan = true;

        // Sesi 3: perulangan while + switch-case untuk menu
        while (jalan) {
            tampilMenu();
            int pilihan = bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tambahPelanggan();
                    break;
                case 2:
                    tampilDaftarPelanggan();
                    break;
                case 3:
                    tagihanPelanggan();
                    break;
                case 4:
                    pembayaranDanIsolir();
                    break;
                case 5:
                    gantiPaket();
                    break;
                case 6:
                    buatTiket();
                    break;
                case 7:
                    kelolaTiket();
                    break;
                case 8:
                    laporanTunggakan();
                    break;
                case 9:
                    demoKonsepJava();
                    break;
                case 0:
                    jalan = false;
                    System.out.println("Terima kasih. Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak valid, coba lagi.");
            }
        }
    }

    // ---------------------------------------------------------------
    // Tampilan menu dan helper input
    // ---------------------------------------------------------------
    static void tampilMenu() {
        System.out.println();
        System.out.println("=== SISTEM PELANGGAN DAN TIKET ISP ===");
        System.out.println("1. Tambah pelanggan baru");
        System.out.println("2. Lihat daftar pelanggan");
        System.out.println("3. Terbitkan dan lihat tagihan");
        System.out.println("4. Pembayaran / isolir / aktifkan");
        System.out.println("5. Ganti paket pelanggan");
        System.out.println("6. Buat tiket (gangguan / instalasi)");
        System.out.println("7. Lihat dan update tiket");
        System.out.println("8. Laporan tunggakan");
        System.out.println("9. Demo konsep Java (Sesi 4)");
        System.out.println("0. Keluar");
    }

    static int bacaInt(String pesan) {
        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim();
            try {
                return Integer.parseInt(teks);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    static double bacaDouble(String pesan) {
        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim();
            try {
                return Double.parseDouble(teks);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    static String bacaTeks(String pesan) {
        System.out.print(pesan);
        return input.nextLine().trim();
    }

    static String rupiah(double nilai) {
        return "Rp " + String.format(Locale.US, "%,.0f", nilai);
    }

    // Sesi 3: perulangan for + break untuk mencari data
    static Pelanggan cariPelanggan(String id) {
        Pelanggan hasil = null;
        for (int i = 0; i < daftarPelanggan.size(); i++) {
            if (daftarPelanggan.get(i).getId().equalsIgnoreCase(id)) {
                hasil = daftarPelanggan.get(i);
                break; // sudah ketemu, hentikan perulangan
            }
        }
        return hasil;
    }

    static Pelanggan pilihPelanggan() {
        if (daftarPelanggan.isEmpty()) {
            System.out.println("Belum ada pelanggan.");
            return null;
        }
        String id = bacaTeks("Masukkan ID pelanggan (contoh PLG-001): ");
        Pelanggan p = cariPelanggan(id);
        if (p == null) {
            System.out.println("Pelanggan tidak ditemukan.");
        }
        return p;
    }

    static Paket pilihPaket() {
        System.out.println("Daftar paket:");
        for (int i = 0; i < katalogPaket.length; i++) {
            Paket pk = katalogPaket[i];
            System.out.println((i + 1) + ". " + pk.getInfo() + " | " + rupiah(pk.hitungTagihan()) + "/bulan");
        }
        int nomor = bacaInt("Pilih nomor paket: ");
        if (nomor < 1 || nomor > katalogPaket.length) {
            System.out.println("Nomor paket tidak valid.");
            return null;
        }
        return katalogPaket[nomor - 1];
    }

    // ---------------------------------------------------------------
    // Modul 1: Pelanggan dan Tagihan
    // ---------------------------------------------------------------
    static void isiDataAwal() {
        daftarPelanggan.add(new Pelanggan("Budi Santoso", 'J', katalogPaket[0]));
        daftarPelanggan.add(new Pelanggan("PT Maju Jaya", 'B', katalogPaket[2]));
    }

    static void tambahPelanggan() {
        String nama = bacaTeks("Nama pelanggan: ");
        if (nama.isEmpty()) {
            System.out.println("Nama tidak boleh kosong.");
            return;
        }
        String wilayah = bacaTeks("Kode wilayah (1 huruf, contoh J): ");
        char kode = wilayah.isEmpty() ? 'X' : Character.toUpperCase(wilayah.charAt(0));

        Paket paket = pilihPaket();
        if (paket == null) {
            return;
        }

        Pelanggan baru = new Pelanggan(nama, kode, paket); // membuat object
        daftarPelanggan.add(baru);
        System.out.println("Pelanggan berhasil ditambahkan dengan ID " + baru.getId());
        System.out.println("Total pelanggan: " + Pelanggan.getJumlahPelanggan()); // static
    }

    static void tampilDaftarPelanggan() {
        if (daftarPelanggan.isEmpty()) {
            System.out.println("Belum ada pelanggan.");
            return;
        }
        System.out.println();
        System.out.println("--- Daftar Pelanggan ---");
        for (Pelanggan p : daftarPelanggan) {
            System.out.println(p.getId() + " | " + p.getNama() + " | wilayah " + p.getKodeWilayah()
                    + " | " + p.getPaket().getInfo() + " | " + p.getStatusLayanan()
                    + " | tunggakan " + rupiah(p.getTunggakan()));
        }
    }

    // Sesi 4: object Pelanggan dikirim sebagai parameter (by reference)
    static void cetakRincianTagihan(Pelanggan p, double tagihanBaru) {
        Paket pk = p.getPaket();
        System.out.println();
        System.out.println("--- Rincian Tagihan ---");
        System.out.println("Pelanggan  : " + p.getNama() + " (" + p.getId() + ")");
        System.out.println("Paket      : " + pk.getInfo() + " [" + pk.getJenis() + "]");
        System.out.println("Tagihan    : " + rupiah(tagihanBaru));
        System.out.println("Total utang: " + rupiah(p.getTunggakan()));
    }

    static void tagihanPelanggan() {
        Pelanggan p = pilihPelanggan();
        if (p == null) {
            return;
        }
        double tagihan = p.terbitkanTagihan();
        cetakRincianTagihan(p, tagihan);
    }

    static void pembayaranDanIsolir() {
        Pelanggan p = pilihPelanggan();
        if (p == null) {
            return;
        }
        System.out.println("Status: " + p.getStatusLayanan() + " | tunggakan " + rupiah(p.getTunggakan()));
        System.out.println("1. Bayar tagihan");
        System.out.println("2. Isolir pelanggan");
        System.out.println("3. Aktifkan pelanggan");
        int pilih = bacaInt("Pilih: ");

        if (pilih == 1) {
            double jumlah = bacaDouble("Jumlah bayar (Rp): ");
            if (p.bayar(jumlah)) {
                System.out.println("Pembayaran dicatat. Sisa tunggakan: " + rupiah(p.getTunggakan()));
            } else {
                System.out.println("Jumlah pembayaran tidak valid.");
            }
        } else if (pilih == 2) {
            p.isolir();
            System.out.println(p.getNama() + " sekarang berstatus " + p.getStatusLayanan());
        } else if (pilih == 3) {
            p.aktifkan();
            System.out.println(p.getNama() + " sekarang berstatus " + p.getStatusLayanan());
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    static void gantiPaket() {
        Pelanggan p = pilihPelanggan();
        if (p == null) {
            return;
        }
        System.out.println("Paket saat ini: " + p.getPaket().getInfo());
        Paket baru = pilihPaket();
        if (baru == null) {
            return;
        }
        p.setPaket(baru);
        System.out.println("Paket diganti menjadi " + baru.getInfo());
        System.out.println("Tagihan bulan depan: " + rupiah(baru.hitungTagihan()));
    }

    // Sesi 3: for + continue (lewati pelanggan tanpa tunggakan)
    static void laporanTunggakan() {
        System.out.println();
        System.out.println("--- Laporan Tunggakan ---");
        double total = 0;
        int jumlah = 0;
        for (Pelanggan p : daftarPelanggan) {
            if (p.getTunggakan() <= 0) {
                continue; // tidak ada tunggakan, lanjut ke pelanggan berikutnya
            }
            System.out.println(p.getId() + " | " + p.getNama() + " | " + rupiah(p.getTunggakan())
                    + " | " + p.getStatusLayanan());
            total += p.getTunggakan();
            jumlah++;
        }
        if (jumlah == 0) {
            System.out.println("Tidak ada pelanggan yang menunggak.");
        } else {
            System.out.println("Jumlah penunggak: " + jumlah + " | total: " + rupiah(total));
        }
    }

    // ---------------------------------------------------------------
    // Modul 2: Tiket
    // ---------------------------------------------------------------
    static void buatTiket() {
        Pelanggan p = pilihPelanggan();
        if (p == null) {
            return;
        }
        System.out.println("1. Tiket gangguan");
        System.out.println("2. Tiket instalasi / pindah alamat");
        int jenis = bacaInt("Pilih jenis: ");
        String deskripsi = bacaTeks("Deskripsi: ");

        Tiket tiket; // variabel bertipe superclass
        if (jenis == 1) {
            tiket = new TiketGangguan(p, deskripsi);
        } else if (jenis == 2) {
            String jadwal = bacaTeks("Jadwal kunjungan (contoh 10 Des 2026 09:00): ");
            tiket = new TiketInstalasi(p, deskripsi, jadwal);
        } else {
            System.out.println("Jenis tidak valid.");
            return;
        }

        daftarTiket.add(tiket);
        System.out.println("Tiket dibuat: " + tiket.getId() + " [" + tiket.getJenis() + "]"
                + " prioritas " + tiket.getLabelPrioritas()
                + ", estimasi " + tiket.getEstimasiJam() + " jam"); // method sesuai subclass
    }

    static void kelolaTiket() {
        if (daftarTiket.isEmpty()) {
            System.out.println("Belum ada tiket.");
            return;
        }
        System.out.println();
        System.out.println("--- Daftar Tiket ---");
        for (Tiket t : daftarTiket) {
            System.out.println(t.getId() + " | " + t.getJenis() + " | " + t.getPelanggan().getNama()
                    + " | " + t.getLabelPrioritas() + " | " + t.getStatus() + " | " + t.getDeskripsi());
        }
        System.out.println("Total tiket dibuat: " + Tiket.getJumlahTiket());

        String id = bacaTeks("ID tiket yang mau diupdate (kosongkan untuk kembali): ");
        if (id.isEmpty()) {
            return;
        }
        Tiket dipilih = null;
        for (Tiket t : daftarTiket) {
            if (t.getId().equalsIgnoreCase(id)) {
                dipilih = t;
                break;
            }
        }
        if (dipilih == null) {
            System.out.println("Tiket tidak ditemukan.");
            return;
        }
        System.out.println("1. OPEN  2. PROGRESS  3. CLOSED");
        int status = bacaInt("Status baru: ");
        if (dipilih.updateStatus(status)) {
            System.out.println("Status " + dipilih.getId() + " sekarang " + dipilih.getStatus());
        } else {
            System.out.println("Pilihan status tidak valid.");
        }
    }

    // ---------------------------------------------------------------
    // Demo konsep Sesi 4: passing parameter, daur hidup objek, static
    // ---------------------------------------------------------------
    static void demoKonsepJava() {
        System.out.println();
        System.out.println("=== DEMO 1: Passing by value (tipe primitif) ===");
        int kuotaGb = 100;
        tambahKuota(kuotaGb);
        System.out.println("Setelah method dipanggil, kuotaGb di main tetap: " + kuotaGb);

        System.out.println();
        System.out.println("=== DEMO 2: Passing by reference (object) ===");
        Paket contoh = new PaketRumahan("Paket Demo", 10, 200000);
        System.out.println("Harga awal      : " + rupiah(contoh.getHargaDasar()));
        naikkanHarga(contoh, 10);
        System.out.println("Setelah naik 10%: " + rupiah(contoh.getHargaDasar()) + " (isi object berubah)");

        gantiReferensi(contoh);
        System.out.println("Setelah gantiReferensi(), nama paket di main tetap: " + contoh.getNama());

        System.out.println();
        System.out.println("=== DEMO 3: Daur hidup objek ===");
        Paket sementara = new PaketBisnis("Paket Sementara", 20, 500000, 100000); // 1. dibuat
        System.out.println("Dibuat   : " + sementara.getInfo());                  // 2. dipakai
        System.out.println("Dipakai  : tagihan " + rupiah(sementara.hitungTagihan()));
        sementara = null;                                                          // 3. tidak dirujuk lagi
        System.out.println("Reference diset null. Object menjadi kandidat garbage collector.");
        System.gc(); // hanya permintaan, JVM yang memutuskan kapan membersihkan

        System.out.println();
        System.out.println("=== DEMO 4: Static ===");
        System.out.println("Pelanggan.getJumlahPelanggan() = " + Pelanggan.getJumlahPelanggan());
        System.out.println("Tiket.getJumlahTiket()         = " + Tiket.getJumlahTiket());
        System.out.println("(dipanggil lewat nama class, tanpa membuat object)");
    }

    // Parameter primitif: yang dikirim adalah SALINAN nilainya
    static void tambahKuota(int kuota) {
        kuota = kuota + 50;
        System.out.println("  di dalam method, kuota menjadi: " + kuota);
    }

    // Parameter object: yang dikirim adalah SALINAN reference ke object yang sama
    static void naikkanHarga(Paket paket, double persen) {
        paket.setHargaDasar(paket.getHargaDasar() * (1 + persen / 100.0));
    }

    // Mengganti reference di dalam method TIDAK mengubah reference milik pemanggil
    static void gantiReferensi(Paket paket) {
        paket = new PaketRumahan("Paket Lain", 5, 100000);
        System.out.println("  di dalam method, paket menunjuk ke: " + paket.getNama());
    }
}
