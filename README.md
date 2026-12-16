# Sistem Manajemen Kost / Kontrakan (Java CLI)

Proyek aplikasi console (CLI) berbasis **Java murni (JDK standar)** untuk memenuhi spesifikasi **UAS Pemrograman Berbasis Objek (PBO)**. Seluruh logika ditulis menggunakan sintaks dasar yang sederhana dan mudah dijelaskan saat presentasi maupun *live coding* (`for-each`, `if-else`, `ArrayList`, dan `Scanner`).

---

## 1. Struktur Folder & Class

Total terdiri dari **13 class aplikasi**, 1 class pengujian otomatis (`TestSistemKost`), 1 class demo alur (`DemoAlurSistemKost`), dan **2 interface**:

```text
UAS_SistemManajemenKost/
├── README.md
├── UML_Class_Diagram.md
└── src/
    ├── Main.java
    ├── TestSistemKost.java
    ├── DemoAlurSistemKost.java
    ├── model/
    │   ├── Kamar.java           (Abstract Class)
    │   ├── KamarReguler.java    (Subclass Kamar)
    │   ├── KamarVIP.java        (Subclass Kamar)
    │   ├── Penghuni.java
    │   ├── DetailBiaya.java
    │   ├── KontrakSewa.java
    │   └── Tagihan.java
    ├── pembayaran/
    │   ├── MetodePembayaran.java (Interface 1)
    │   ├── BayarTunai.java
    │   └── BayarTransfer.java
    ├── notifikasi/
    │   ├── Notifikasi.java       (Interface 2)
    │   ├── NotifikasiTagihan.java
    │   └── NotifikasiLunas.java
    └── service/
        └── KostManager.java
```

---

## 2. Tiga Alur Bisnis Utama

1. **Alur 1 — Cek Kamar & Pendaftaran Penghuni Baru**
   - `KostManager` menyimpan data awal otomatis (`R101`, `R102`, `V201`, `V202`, 1 `Penghuni`, dan 1 `KontrakSewa` aktif pada `R101`).
   - Saat menampilkan daftar kamar, loop `ArrayList<Kamar>` memanggil `hitungBiayaSewa()` dan `getFasilitas()` secara polimorfik (*Dynamic Dispatch*).
   - Saat mendaftarkan penghuni baru ke kamar yang masih tersedia, sistem membuat objek `Penghuni` dan `KontrakSewa` baru, lalu otomatis mengubah status `kamar.setTersedia(false)`.

2. **Alur 2 — Pembuatan Tagihan Bulanan & Pengingat Tagihan**
   - Sistem membuat `Tagihan` baru untuk `KontrakSewa` yang masih aktif.
   - Pengguna/sistem dapat menambahkan komponen biaya tambahan (`Listrik`, `Air`, `Denda`, dll.) melalui `tagihan.tambahBiaya(namaKomponen, nominal)` yang menginstansiasi `DetailBiaya` di dalam `Tagihan` (*Composition*).
   - `hitungTotalTagihan()` menjumlahkan biaya sewa kamar dari `kontrak.getKamar().hitungBiayaSewa()` (*Dynamic Dispatch*) ditambah seluruh `DetailBiaya`.
   - Setelah tagihan terbentuk, `KostManager` mengirim pengingat tagihan melalui `NotifikasiTagihan` (*Dependency*).

3. **Alur 3 — Pembayaran Tagihan & Konfirmasi Lunas**
   - `KostManager.prosesPembayaranTagihan(idTagihan, metodePembayaran)` menerima parameter bertipe interface `MetodePembayaran` (*Strategy Pattern* & *Dependency*).
   - Jika memilih `BayarTunai`, sistem memvalidasi apakah `uangDiberikan >= totalBayar` lalu menghitung kembalian. Jika memilih `BayarTransfer`, sistem menampilkan rincian bank dan nomor rekening tujuan.
   - Bila pembayaran berhasil, `tagihan.setLunas(true)` dan `KostManager` mengirim bukti lunas lewat `NotifikasiLunas` (*Dependency*).

---

## 3. Penerapan Konsep OOP & Relasi Antar-Class

| Konsep / Relasi | Implementasi di Proyek |
|---|---|
| **Encapsulation** | Seluruh atribut di semua class bersifat `private` dengan getter/setter dan validasi input (harga/nominal/uang tidak boleh negatif, teks ID/nama tidak boleh kosong, *defensive copy* pada getter list). |
| **Abstraction** | `Kamar` sebagai *abstract class* dengan method abstrak `hitungBiayaSewa()` dan `getFasilitas()`; `MetodePembayaran` dan `Notifikasi` sebagai *interface*. |
| **Inheritance** | `KamarReguler extends Kamar` dan `KamarVIP extends Kamar`. |
| **Polymorphism (Dynamic Dispatch)** | `ArrayList<Kamar>` di `KostManager`, pemanggilan `kontrak.getKamar().hitungBiayaSewa()` di `Tagihan`, serta referensi `MetodePembayaran` dan `Notifikasi`. |
| **Association** | `KontrakSewa` terhubung ke `Penghuni` dan `Kamar`; `Tagihan` terhubung ke `KontrakSewa`. |
| **Composition** | `Tagihan` memiliki `ArrayList<DetailBiaya>` dan menginstansiasi `new DetailBiaya(...)` langsung di dalam `tambahBiaya(...)`. |
| **Aggregation** | `KostManager` mengelola `ArrayList<Kamar>`, `ArrayList<Penghuni>`, `ArrayList<KontrakSewa>`, dan `ArrayList<Tagihan>`. |
| **Dependency** | `KostManager` dan `Main` menggunakan `MetodePembayaran`, `NotifikasiTagihan`, dan `NotifikasiLunas` secara lokal/melalui parameter method. |

### Alasan Pemilihan Strategy Pattern (`MetodePembayaran`)
- Memisahkan mekanisme pembayaran (`BayarTunai`, `BayarTransfer`) dari logika bisnis `KostManager`.
- `KostManager` cukup bergantung pada interface `MetodePembayaran`, sehingga menambah metode pembayaran baru (misalnya `BayarQRIS` atau `BayarEWallet`) cukup dengan membuat class baru yang mengimplementasikan `MetodePembayaran` tanpa mengubah kode `KostManager` (*Open/Closed Principle*).

---

## 4. Cara Compile & Menjalankan lewat Terminal

Masuk ke folder proyek `UAS_SistemManajemenKost`:

```bash
cd "UAS_SistemManajemenKost"
mkdir -p out
javac --release 25 -d out src/model/*.java src/pembayaran/*.java src/notifikasi/*.java src/service/*.java src/Main.java src/TestSistemKost.java src/DemoAlurSistemKost.java
```

> **Catatan:** Jika versi `javac` dan `java` di sistem Anda sama (misal sama-sama JDK 25 atau 21), flag `--release 25` boleh dihilangkan (`javac -d out ...`). Pada environment dengan `javac 27` dan `java 25`, gunakan `--release 25`.

### Menjalankan Pengujian Otomatis (`TestSistemKost`)
```bash
java -cp out TestSistemKost
```

### Menjalankan Demo Alur Sistem (`DemoAlurSistemKost`)
```bash
java -cp out DemoAlurSistemKost
```

Demo ini menampilkan alur bisnis secara berurutan: melihat kamar, mendaftarkan penghuni, menolak pendaftaran ke kamar terisi, membuat tagihan beserta biaya listrik dan air, mengirim notifikasi, lalu membayar melalui transfer dan melihat status akhir.

### Menjalankan Aplikasi CLI Interaktif (`Main`)
```bash
java -cp out Main
```

---

## 5. Ringkasan Skenario Pengujian (`TestSistemKost`)

`TestSistemKost.java` memverifikasi 5 kelompok skenario (mencetak `[PASS]` / `[FAIL]` tanpa library eksternal):
1. **Enkapsulasi & Validasi:** menolak harga dasar kamar negatif, biaya fasilitas VIP negatif, nominal `DetailBiaya` negatif, setter harga negatif, dan nominal tunai negatif.
2. **Dynamic Dispatch Kamar:** memastikan referensi `Kamar` untuk `KamarReguler` menghitung sewa `750000` dan `KamarVIP` menghitung sewa `1550000` serta mengembalikan fasilitas sesuai tipe objeknya.
3. **Data Awal & Alur 1:** memverifikasi data awal minimal (`2 KamarReguler`, `2 KamarVIP`, `1 Penghuni`, `1 KontrakSewa` aktif), pendaftaran penghuni baru ke kamar tersedia (`V201`) mengubah `tersedia` menjadi `false`, dan kamar terisi menolak pendaftaran ulang.
4. **Composition & Total Tagihan:** menambah komponen `Listrik` (`150000`) dan `Air` (`50000`) via `tambahBiaya`, memverifikasi *defensive copy*, dan menghitung total `1750000` (sewa VIP + detail biaya).
5. **Strategy Pattern Pembayaran & Status Lunas:** menguji `BayarTunai` gagal saat uang kurang dan berhasil saat uang cukup, menguji `BayarTransfer`, memastikan status `lunas` berubah menjadi `true`, serta menolak pembayaran ulang pada tagihan yang sudah lunas.
