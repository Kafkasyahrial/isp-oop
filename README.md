# Sistem Pelanggan dan Tiket ISP (Java Console)

Tugas 1 Individu - Pemrograman Berorientasi Objek (Sesi 1 sampai 5).

Aplikasi console sederhana untuk mengelola pelanggan, tagihan, dan tiket layanan sebuah ISP.
Studi kasus ini dipilih karena dekat dengan pekerjaan sehari-hari di bidang ISP.

## Fitur

1. Tambah pelanggan baru
2. Lihat daftar pelanggan
3. Terbitkan dan lihat tagihan (berbeda untuk paket rumahan dan bisnis)
4. Pembayaran, isolir, dan aktifkan pelanggan
5. Ganti paket pelanggan
6. Buat tiket gangguan atau instalasi
7. Lihat dan update status tiket
8. Laporan tunggakan
9. Demo konsep Java (passing parameter, daur hidup objek, static)

## Struktur Class

| File | Peran |
|---|---|
| `Paket.java` | Superclass paket internet |
| `PaketRumahan.java` | Subclass, tagihan = harga dikurangi diskon |
| `PaketBisnis.java` | Subclass, tagihan = harga ditambah biaya IP publik |
| `Pelanggan.java` | Data pelanggan, tagihan, dan status layanan |
| `Tiket.java` | Superclass tiket |
| `TiketGangguan.java` | Subclass, prioritas otomatis tinggi untuk pelanggan bisnis |
| `TiketInstalasi.java` | Subclass, punya jadwal kunjungan |
| `Main.java` | Menu utama dan alur program |

## Pemetaan ke Materi

| Sesi | Materi | Contoh penerapan |
|---|---|---|
| 1 | Konsep OOP dan Java | Pelanggan, Paket, dan Tiket sebagai objek dengan atribut dan behaviour |
| 2 | Class, object, variabel | Banyak class dan object; tipe `String`, `int`, `double`, `char`, `boolean` |
| 3 | Constructor, modifier, if-else, switch, perulangan | Constructor berparameter; atribut `private` dengan getter/setter; menu `switch`; `for`, `while`, `break`, `continue` |
| 4 | `this`, passing parameter, daur hidup, `static` | `this.nama = nama`; menu 9 (demo by value vs by reference); counter `static` |
| 5 | Inheritance | `extends`, `super()`, `protected`, override `hitungTagihan()` |

Setiap file sumber berisi komentar `Sesi X` yang menunjukkan bagian kode untuk materi tersebut.

## Cara Menjalankan

Syarat: JDK 11 atau lebih baru (`java -version` dan `javac -version` harus tampil).

```
javac *.java
java Main
```

Atau buka folder ini di IDE (IntelliJ IDEA, NetBeans, Eclipse, VS Code), lalu jalankan `Main.java`.

## Catatan

- Data hanya disimpan di memori, jadi hilang ketika program ditutup.
- Nama paket dan harga bersifat fiktif.
- Dua pelanggan contoh dibuat otomatis saat program mulai.

## Video Penjelasan

Link video: (isi di sini)
