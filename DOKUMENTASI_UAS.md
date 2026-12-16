# Dokumentasi UAS
## Sistem Manajemen Kost / Kontrakan

**Mata Kuliah:** Pemrograman Berorientasi Objek  
**Disusun oleh:** [Nama Mahasiswa]  
**NIM:** [NIM]  
**Kelas:** [Kelas]  
**Dosen Pengampu:** [Nama Dosen]  
**Program Studi:** [Program Studi]  
**Tahun Akademik:** [Tahun Akademik]

> Sebelum dokumen diekspor ke PDF, ganti semua keterangan dalam tanda kurung siku dengan identitas yang benar.

---

## Abstrak

Sistem Manajemen Kost / Kontrakan merupakan aplikasi berbasis command-line interface (CLI) yang dibuat menggunakan Java. Program ini membantu mengelola data kamar, penghuni, kontrak sewa, tagihan bulanan, pembayaran, dan notifikasi. Pengguna dapat melihat kamar, mendaftarkan penghuni ke kamar tersedia, membuat tagihan beserta biaya tambahan, lalu memproses pembayaran secara tunai atau transfer.

Program ini menerapkan konsep pemrograman berorientasi objek, yaitu enkapsulasi, abstraksi, inheritance, dan polimorfisme. Pola desain yang diterapkan secara jelas adalah **Strategy Pattern** pada mekanisme pembayaran. Data disimpan sementara di dalam koleksi `ArrayList`; program belum menggunakan basis data atau layanan pembayaran eksternal.

**Kata kunci:** Java, PBO, kost, Strategy Pattern, UML, CLI.

---

## Daftar Isi

1. [Pendahuluan](#1-pendahuluan)
2. [Tujuan dan Ruang Lingkup](#2-tujuan-dan-ruang-lingkup)
3. [Gambaran Sistem dan Arsitektur](#3-gambaran-sistem-dan-arsitektur)
4. [Penjelasan Kelas](#4-penjelasan-kelas)
5. [Konsep OOP dan Design Pattern](#5-konsep-oop-dan-design-pattern)
6. [Alur Kerja Sistem](#6-alur-kerja-sistem)
7. [UML](#7-uml)
8. [Cara Menjalankan Program](#8-cara-menjalankan-program)
9. [Pengujian](#9-pengujian)
10. [Batasan dan Pengembangan](#10-batasan-dan-pengembangan)
11. [Kesimpulan](#11-kesimpulan)

---

## 1. Pendahuluan

Pengelolaan kost melibatkan beberapa informasi yang saling berkaitan. Satu kamar memiliki tipe dan harga sewa; penghuni menempati kamar melalui kontrak; kontrak menjadi dasar pembuatan tagihan; dan tagihan dapat dibayar menggunakan metode yang berbeda. Jika informasi tersebut tidak dikelola dengan baik, pemilik kost dapat kesulitan mengetahui ketersediaan kamar, status kontrak, rincian tagihan, serta status pembayaran.

Program ini dibuat sebagai contoh penerapan PBO untuk memodelkan proses tersebut. Sistem menyediakan aplikasi CLI yang dapat digunakan melalui menu teks. Perancangan kelas membagi tanggung jawab antara model data, pengelola proses bisnis, metode pembayaran, dan notifikasi.

---

## 2. Tujuan dan Ruang Lingkup

### 2.1 Tujuan

Tujuan pembuatan program ini adalah:

1. Memodelkan objek-objek utama dalam pengelolaan kost menggunakan kelas Java.
2. Menerapkan prinsip PBO pada relasi antarobjek dan perilaku program.
3. Menunjukkan penggunaan Strategy Pattern untuk memisahkan variasi cara pembayaran.
4. Menyediakan simulasi alur pendaftaran, penagihan, pembayaran, dan notifikasi.
5. Menyediakan pengujian sederhana untuk memeriksa perilaku utama program.

### 2.2 Ruang lingkup fitur

- Menampilkan daftar kamar, harga sewa, fasilitas, dan status ketersediaan.
- Mendaftarkan penghuni baru ke kamar yang tersedia.
- Membuat kontrak sewa aktif ketika penghuni berhasil didaftarkan.
- Membuat tagihan dari kontrak aktif.
- Menambahkan komponen biaya, misalnya listrik, air, atau denda.
- Menghitung total tagihan berdasarkan sewa kamar dan biaya tambahan.
- Memproses pembayaran tunai atau transfer.
- Mengubah status tagihan menjadi lunas setelah pembayaran dinyatakan berhasil.
- Menampilkan notifikasi tagihan dan konfirmasi lunas pada console.

### 2.3 Di luar ruang lingkup

Program ini belum menyediakan login pengguna, basis data, pengelolaan transaksi bank sungguhan, pengiriman SMS/email, ekspor laporan, maupun penghitungan kalender tagihan otomatis.

---

## 3. Gambaran Sistem dan Arsitektur

### 3.1 Struktur paket

| Paket / kelas | Tanggung jawab |
|---|---|
| `model` | Mewakili data dan aturan dasar kamar, penghuni, kontrak, tagihan, dan biaya. |
| `pembayaran` | Menentukan kontrak metode pembayaran serta implementasi tunai dan transfer. |
| `notifikasi` | Menentukan kontrak notifikasi serta implementasi pesan tagihan dan lunas. |
| `service` | Mengelola data aplikasi dan mengoordinasikan proses bisnis melalui `KostManager`. |
| `Main` | Menyediakan menu interaktif, menerima input, dan memanggil service. |
| `DemoAlurSistemKost` | Menjalankan contoh skenario sistem secara berurutan. |
| `TestSistemKost` | Menjalankan pengujian tanpa framework eksternal. |

### 3.2 Arsitektur sederhana

Secara konseptual, program dapat dibaca sebagai tiga lapisan:

1. **Antarmuka CLI:** `Main` membaca pilihan pengguna dan membentuk objek metode pembayaran.
2. **Service:** `KostManager` memeriksa data dan mengoordinasikan pendaftaran, tagihan, pembayaran, serta notifikasi.
3. **Model dan implementasi pendukung:** kelas `model` menyimpan keadaan domain; paket `pembayaran` dan `notifikasi` menyediakan perilaku yang dapat dipanggil service.

Alur sederhananya:

```text
Pengguna
   |
   v
Main (menu CLI)
   |
   v
KostManager (proses bisnis)
   |----------------------|
   v                      v
Model kost           Pembayaran / Notifikasi
```

### 3.3 Data awal

Ketika `KostManager` dibuat, sistem mengisi data awal:

- Kamar reguler `R101` dengan harga dasar Rp750.000.
- Kamar reguler `R102` dengan harga dasar Rp800.000.
- Kamar VIP `V201` dengan harga dasar Rp1.200.000 dan biaya fasilitas Rp350.000.
- Kamar VIP `V202` dengan harga dasar Rp1.300.000 dan biaya fasilitas Rp400.000.
- Penghuni awal `P001`, Budi Santoso.
- Kontrak aktif `K001` untuk kamar `R101`; kamar tersebut ditandai tidak tersedia.

Nilai tersebut merupakan data simulasi di dalam program. Data yang ditambahkan selama aplikasi berjalan disimpan dalam `ArrayList` dan akan hilang saat aplikasi dimulai ulang.

---

## 4. Penjelasan Kelas

### 4.1 Kelas kamar

#### `Kamar`

`Kamar` adalah abstract class untuk informasi dan perilaku umum semua tipe kamar. Kelas ini menyimpan nomor kamar, harga dasar, dan status ketersediaan. Metode `hitungBiayaSewa()` serta `getFasilitas()` dideklarasikan abstrak agar setiap jenis kamar menentukan perhitungannya sendiri.

#### `KamarReguler`

`KamarReguler` mewarisi `Kamar`. Biaya sewanya sama dengan harga dasar dan fasilitasnya berupa kasur serta lemari.

#### `KamarVIP`

`KamarVIP` juga mewarisi `Kamar`, dengan atribut tambahan `biayaFasilitasTambahan`. Biaya sewa dihitung sebagai:

```text
harga dasar + biaya fasilitas tambahan
```

Fasilitas VIP yang ditampilkan mencakup kasur, lemari, AC, Wi-Fi, dan kamar mandi dalam.

### 4.2 Kelas penghuni dan kontrak

#### `Penghuni`

Menyimpan ID penghuni, nama, dan nomor HP. Nilai teks penting tidak boleh `null` atau kosong.

#### `KontrakSewa`

Menyimpan ID kontrak, referensi ke satu `Penghuni`, referensi ke satu `Kamar`, tanggal masuk, dan status aktif. Kontrak baru secara default berstatus aktif.

### 4.3 Kelas tagihan dan biaya

#### `Tagihan`

Menyimpan ID tagihan, bulan, referensi kontrak, status lunas, serta daftar `DetailBiaya`. Status tagihan baru secara default belum lunas. Total tagihan dihitung dari biaya sewa kamar pada kontrak ditambah seluruh biaya tambahan.

Metode `getDaftarDetailBiaya()` mengembalikan salinan list agar pemanggil tidak dapat menambah atau menghapus elemen dari list internal secara langsung. Salinan tersebut adalah salinan struktur list; objek biaya di dalamnya tetap merupakan objek yang sama.

#### `DetailBiaya`

Mewakili satu komponen biaya, berisi nama komponen dan nominal. Objeknya dibuat melalui `Tagihan.tambahBiaya(...)`.

### 4.4 Pembayaran

#### `MetodePembayaran`

Interface yang menetapkan operasi `prosesBayar(totalBayar)` dan `getNamaMetode()`. Service dapat memproses pembayaran melalui kontrak ini tanpa harus bergantung pada satu implementasi saja.

#### `BayarTunai`

Menyimpan uang yang diberikan. Pembayaran gagal jika uang kurang dari total tagihan; jika mencukupi, metode menghitung dan menampilkan kembalian.

#### `BayarTransfer`

Menyimpan nama bank dan nomor rekening. Dalam simulasi ini, metode menampilkan rincian transfer dan mengembalikan hasil berhasil. Tidak ada komunikasi atau verifikasi dengan bank.

### 4.5 Notifikasi

#### `Notifikasi`

Interface yang mendefinisikan operasi `kirim(namaPenerima, pesan)`.

#### `NotifikasiTagihan` dan `NotifikasiLunas`

Kedua kelas mengimplementasikan `Notifikasi`. Perbedaannya terdapat pada jenis pesan/prefix yang dicetak ke console. Keduanya belum menggunakan layanan pengiriman pesan eksternal.

### 4.6 `KostManager`

`KostManager` adalah pusat pengelolaan data dan proses bisnis. Kelas ini menyimpan koleksi kamar, penghuni, kontrak, dan tagihan; mencari data berdasarkan ID; mendaftarkan penghuni; membuat tagihan; serta mengoordinasikan pembayaran dan notifikasi.

Kelas ini tidak berfungsi sebagai basis data permanen. Semua data hanya berada dalam memori selama proses aplikasi berjalan.

### 4.7 Kelas pemanggil dan pendukung

- `Main` menampilkan menu CLI, membaca input, dan menyerahkan proses kepada `KostManager`.
- `DemoAlurSistemKost` menunjukkan contoh alur penggunaan dengan data yang telah ditentukan.
- `TestSistemKost` menjalankan pemeriksaan kondisi dengan mencetak hasil `[PASS]` atau `[FAIL]`. Keduanya adalah kelas pendukung, bukan objek domain utama.

---

## 5. Konsep OOP dan Design Pattern

### 5.1 Enkapsulasi

Atribut pada kelas model disimpan sebagai `private`. Akses dilakukan melalui getter dan setter. Setter atau konstruktor tertentu memeriksa input, misalnya menolak nama kosong dan nominal negatif. Pola ini mengurangi kemungkinan keadaan objek menjadi tidak valid.

### 5.2 Abstraksi

`Kamar` mendefinisikan hal yang umum bagi semua kamar tanpa menentukan seluruh detail implementasi. Subclass mengisi perhitungan sewa dan fasilitasnya. Interface `MetodePembayaran` dan `Notifikasi` juga menyediakan kontrak tanpa mengikat pemakai pada satu implementasi.

### 5.3 Inheritance

`KamarReguler` dan `KamarVIP` mewarisi atribut serta perilaku umum dari `Kamar`. `KamarVIP` menambahkan biaya fasilitas, sementara masing-masing subclass mengimplementasikan perilaku khususnya.

### 5.4 Polimorfisme dan dynamic dispatch

Koleksi kamar di `KostManager` bertipe `ArrayList<Kamar>`, sehingga dapat menyimpan objek `KamarReguler` maupun `KamarVIP`. Ketika program memanggil `hitungBiayaSewa()` pada referensi `Kamar`, Java memilih implementasi berdasarkan tipe objek sesungguhnya.

Prinsip yang sama tampak pada pembayaran: variabel bertipe `MetodePembayaran` dapat menunjuk ke `BayarTunai` atau `BayarTransfer`, dan pemanggilan `prosesBayar()` menjalankan implementasi yang sesuai.

### 5.5 Strategy Pattern

Elemen Strategy Pattern pada program:

| Peran | Kelas |
|---|---|
| Strategy | `MetodePembayaran` |
| Concrete Strategy | `BayarTunai`, `BayarTransfer` |
| Context/pemakai strategi | `KostManager` |
| Pemilihan strategi | `Main`, berdasarkan pilihan pengguna |

`Main` membuat objek pembayaran sesuai input, lalu memberikan objek itu kepada `KostManager.prosesPembayaranTagihan(...)`. `KostManager` menghitung tagihan dan memanggil `prosesBayar(...)` melalui interface. Untuk menambah metode baru, misalnya QRIS, implementasi baru dapat dibuat dengan mengimplementasikan `MetodePembayaran`; alur pemrosesan inti di service tetap dapat menggunakan kontrak yang sama. Menu CLI tetap perlu diperbarui agar pengguna dapat memilih metode tambahan tersebut.

### 5.6 Bukan pola desain tambahan

Pemisahan paket model, service, dan CLI membantu mengorganisasi kode, tetapi proyek ini tidak perlu diklaim sebagai implementasi MVC formal. Demikian pula, penggunaan interface notifikasi menunjukkan abstraksi dan polimorfisme, tetapi pemilihan implementasi notifikasi saat ini dilakukan langsung di `KostManager`, bukan sebagai strategi yang dipilih pengguna.

---

## 6. Alur Kerja Sistem

### 6.1 Melihat kamar dan mendaftarkan penghuni

1. `Main` meminta `KostManager` menampilkan daftar kamar.
2. Manager mengiterasi `ArrayList<Kamar>`.
3. Harga dan fasilitas diperoleh melalui metode polimorfik pada tipe kamar aktual.
4. Pengguna memilih kamar dan memasukkan data penghuni serta kontrak.
5. Manager memastikan kamar ditemukan dan tersedia, serta ID penghuni dan kontrak belum digunakan.
6. Jika valid, manager membuat `Penghuni` dan `KontrakSewa`, menambahkan data ke koleksi, lalu mengubah status kamar menjadi tidak tersedia.
7. Jika pemeriksaan gagal, pendaftaran ditolak dan pesan alasan ditampilkan.

### 6.2 Membuat tagihan

1. Pengguna memasukkan ID kontrak, ID tagihan, dan bulan tagihan.
2. Manager memastikan ID tagihan belum digunakan, kontrak ditemukan, dan kontrak masih aktif.
3. Manager membuat `Tagihan` baru dengan status belum lunas.
4. Biaya tambahan, seperti listrik atau air, dimasukkan melalui `tambahBiaya(...)`.
5. `Tagihan` membuat objek `DetailBiaya` untuk setiap biaya tambahan.
6. Total dihitung dari sewa kamar ditambah seluruh komponen biaya.
7. Manager mengirim pesan pengingat menggunakan `NotifikasiTagihan`.

Contoh: kamar VIP berharga Rp1.200.000 ditambah fasilitas Rp350.000, listrik Rp150.000, dan air Rp50.000 menghasilkan total Rp1.750.000.

### 6.3 Membayar tagihan

1. Pengguna memilih tagihan dan metode pembayaran.
2. `Main` membuat `BayarTunai` atau `BayarTransfer`.
3. `KostManager` menolak input metode kosong, ID tagihan yang tidak ditemukan, atau tagihan yang sudah lunas.
4. Manager menghitung total dan meminta objek metode pembayaran memprosesnya.
5. Jika strategi mengembalikan `true`, manager menandai tagihan lunas dan mengirim notifikasi lunas.
6. Jika pembayaran gagal, misalnya uang tunai kurang, status tagihan tetap belum lunas.

---

## 7. UML

### 7.1 Notasi yang digunakan

| Notasi | Arti |
|---|---|
| `+` | Anggota `public` |
| `-` | Anggota `private` |
| `<|--` | Inheritance |
| `<|..` | Realization / implementasi interface |
| `-->` | Association yang dapat dinavigasi |
| `*--` | Composition |
| `o--` | Aggregation |
| `..>` | Dependency |
| `1`, `0..*` | Kardinalitas / multiplicity |

### 7.2 Class diagram

Diagram berikut menampilkan kelas inti, atribut penting, operasi utama, dan relasinya. Detail getter/setter yang berulang sengaja diringkas agar diagram lebih mudah dibaca.

```mermaid
classDiagram
    direction LR

    class Kamar {
        <<abstract>>
        -String nomorKamar
        -double hargaDasar
        -boolean tersedia
        +hitungBiayaSewa() double
        +getFasilitas() String
        +getInfoSingkat() String
    }

    class KamarReguler {
        +hitungBiayaSewa() double
        +getFasilitas() String
    }

    class KamarVIP {
        -double biayaFasilitasTambahan
        +hitungBiayaSewa() double
        +getFasilitas() String
    }

    class Penghuni {
        -String idPenghuni
        -String nama
        -String noHp
    }

    class KontrakSewa {
        -String idKontrak
        -Penghuni penghuni
        -Kamar kamar
        -String tanggalMasuk
        -boolean aktif
    }

    class Tagihan {
        -String idTagihan
        -KontrakSewa kontrak
        -String bulan
        -ArrayList~DetailBiaya~ daftarDetailBiaya
        -boolean lunas
        +tambahBiaya(namaKomponen, nominal) void
        +hitungTotalTagihan() double
    }

    class DetailBiaya {
        -String namaKomponen
        -double nominal
    }

    class MetodePembayaran {
        <<interface>>
        +prosesBayar(totalBayar) boolean
        +getNamaMetode() String
    }

    class BayarTunai {
        -double uangDiberikan
        +prosesBayar(totalBayar) boolean
    }

    class BayarTransfer {
        -String namaBank
        -String nomorRekening
        +prosesBayar(totalBayar) boolean
    }

    class Notifikasi {
        <<interface>>
        +kirim(namaPenerima, pesan) void
    }

    class NotifikasiTagihan {
        +kirim(namaPenerima, pesan) void
    }

    class NotifikasiLunas {
        +kirim(namaPenerima, pesan) void
    }

    class KostManager {
        -ArrayList~Kamar~ daftarKamar
        -ArrayList~Penghuni~ daftarPenghuni
        -ArrayList~KontrakSewa~ daftarKontrak
        -ArrayList~Tagihan~ daftarTagihan
        +daftarPenghuniBaru(...) KontrakSewa
        +buatTagihan(...) Tagihan
        +kirimNotifikasiTagihan(tagihan) void
        +prosesPembayaranTagihan(id, metode) boolean
    }

    class Main {
        +main(args) void
    }

    Kamar <|-- KamarReguler
    Kamar <|-- KamarVIP

    MetodePembayaran <|.. BayarTunai
    MetodePembayaran <|.. BayarTransfer
    Notifikasi <|.. NotifikasiTagihan
    Notifikasi <|.. NotifikasiLunas

    KontrakSewa "0..*" --> "1" Penghuni : penghuni
    KontrakSewa "0..*" --> "1" Kamar : kamar
    Tagihan "0..*" --> "1" KontrakSewa : kontrak
    Tagihan "1" *-- "0..*" DetailBiaya : rincian biaya

    KostManager "1" o-- "0..*" Kamar : mengelola
    KostManager "1" o-- "0..*" Penghuni : mengelola
    KostManager "1" o-- "0..*" KontrakSewa : mengelola
    KostManager "1" o-- "0..*" Tagihan : mengelola

    KostManager ..> MetodePembayaran : menggunakan
    KostManager ..> Notifikasi : mengirim
    Main ..> KostManager : memanggil
    Main ..> MetodePembayaran : memilih strategi
```

### 7.3 Penjelasan relasi dan kardinalitas

- **Inheritance kamar:** `KamarReguler` dan `KamarVIP` adalah variasi dari `Kamar`.
- **Implementasi interface:** dua kelas pembayaran memenuhi kontrak `MetodePembayaran`; dua kelas notifikasi memenuhi kontrak `Notifikasi`.
- **Kontrak–penghuni:** setiap kontrak menyimpan satu referensi penghuni. Seorang penghuni dapat direferensikan oleh nol atau lebih kontrak sepanjang data program.
- **Kontrak–kamar:** setiap kontrak menyimpan satu referensi kamar. Sebuah kamar dapat direferensikan oleh nol atau lebih kontrak sepanjang data program; program saat ini mencegah pendaftaran baru pada kamar yang sedang tidak tersedia.
- **Tagihan–kontrak:** setiap tagihan merujuk satu kontrak; satu kontrak dapat menjadi dasar nol atau lebih tagihan.
- **Composition tagihan–detail biaya:** tagihan membuat detail biaya melalui `tambahBiaya(...)`, dan detail dikelola sebagai bagian rincian tagihan.
- **Aggregation manager–data:** manager menyimpan koleksi objek domain. Wajik kosong menunjukkan pengelolaan koleksi, bukan klaim bahwa seluruh objek domain hanya dapat hidup selama manager hidup.
- **Dependency:** `Main` memanggil service dan membentuk strategi pembayaran; `KostManager` menggunakan interface pembayaran dan notifikasi dalam prosesnya.

### 7.4 Sequence diagram pendaftaran penghuni

Diagram ini menggambarkan skenario pendaftaran berhasil. Jika kamar tidak tersedia atau ID sudah digunakan, manager menolak proses dan tidak membuat kontrak baru.

```mermaid
sequenceDiagram
    actor Pengguna
    participant Main
    participant Manager as KostManager
    participant Kamar
    participant Penghuni
    participant Kontrak as KontrakSewa

    Pengguna->>Main: Isi data penghuni, kamar, dan kontrak
    Main->>Manager: daftarPenghuniBaru(...)
    Manager->>Manager: cariKamar(nomorKamar)
    Manager->>Kamar: periksa tersedia
    Kamar-->>Manager: tersedia
    Manager->>Manager: periksa ID penghuni dan kontrak
    Manager->>Penghuni: buat objek penghuni
    Manager->>Kontrak: buat kontrak penghuni dan kamar
    Manager->>Kamar: setTersedia(false)
    Manager-->>Main: kembalikan kontrak
    Main-->>Pengguna: tampilkan hasil pendaftaran
```

### 7.5 Sequence diagram tagihan

```mermaid
sequenceDiagram
    actor Pengguna
    participant Main
    participant Manager as KostManager
    participant Kontrak as KontrakSewa
    participant Tagihan
    participant Kamar
    participant Detail as DetailBiaya
    participant Notif as NotifikasiTagihan

    Pengguna->>Main: Masukkan ID kontrak dan tagihan
    Main->>Manager: buatTagihan(...)
    Manager->>Manager: validasi ID dan kontrak aktif
    Manager->>Tagihan: buat tagihan untuk kontrak
    Manager-->>Main: kembalikan tagihan
    Pengguna->>Main: Masukkan biaya tambahan
    Main->>Tagihan: tambahBiaya(nama, nominal)
    Tagihan->>Detail: buat DetailBiaya
    Main->>Tagihan: hitungTotalTagihan()
    Tagihan->>Kontrak: ambil kamar dari kontrak
    Kontrak-->>Tagihan: objek kamar
    Tagihan->>Kamar: hitungBiayaSewa()
    Kamar-->>Tagihan: biaya sewa sesuai tipe kamar
    Tagihan-->>Main: total tagihan
    Main->>Manager: kirimNotifikasiTagihan(tagihan)
    Manager->>Notif: kirim(nama, pesan)
    Notif-->>Pengguna: tampilkan pengingat di console
```

### 7.6 Sequence diagram pembayaran

```mermaid
sequenceDiagram
    actor Pengguna
    participant Main
    participant Manager as KostManager
    participant Tagihan
    participant Strategi as MetodePembayaran
    participant Notif as NotifikasiLunas

    Pengguna->>Main: Pilih tagihan dan metode
    Main->>Main: Buat BayarTunai atau BayarTransfer
    Main->>Manager: prosesPembayaranTagihan(id, strategi)
    Manager->>Manager: cariTagihan(id)
    Manager->>Tagihan: periksa status lunas
    Manager->>Tagihan: hitungTotalTagihan()
    Tagihan-->>Manager: total
    Manager->>Strategi: prosesBayar(total)
    alt Pembayaran berhasil
        Strategi-->>Manager: true
        Manager->>Tagihan: setLunas(true)
        Manager->>Notif: kirim(nama, pesan lunas)
        Notif-->>Pengguna: tampilkan konfirmasi di console
        Manager-->>Main: true
    else Pembayaran gagal
        Strategi-->>Manager: false
        Manager-->>Main: false
    end
```

---

## 8. Cara Menjalankan Program

### 8.1 Persyaratan

- Java Development Kit (JDK) yang mendukung Java 25.
- Terminal atau command prompt.
- Direktori kerja berada di folder proyek.

Pada lingkungan pengembangan yang digunakan untuk verifikasi dokumentasi ini, `java` menggunakan versi 25 dan `javac` versi 27. Flag `--release 25` memastikan hasil kompilasi mengikuti target Java 25.

### 8.2 Kompilasi

Jalankan dari folder utama proyek:

```bash
mkdir -p out
javac --release 25 -d out src/model/*.java src/pembayaran/*.java src/notifikasi/*.java src/service/*.java src/Main.java src/TestSistemKost.java src/DemoAlurSistemKost.java
```

### 8.3 Menjalankan aplikasi CLI

```bash
java -cp out Main
```

Pilih menu yang ditampilkan. Menu utama menyediakan fitur melihat kamar, mendaftarkan penghuni, membuat tagihan, membayar tagihan, melihat kontrak/tagihan, serta demo polimorfisme dan Strategy Pattern.

### 8.4 Menjalankan demo dan pengujian

```bash
java -cp out DemoAlurSistemKost
java -cp out TestSistemKost
```

`DemoAlurSistemKost` menampilkan skenario penggunaan dari melihat kamar sampai pembayaran transfer. `TestSistemKost` menjalankan pengujian otomatis sederhana tanpa library tambahan.

---

## 9. Pengujian

Pengujian yang disediakan dalam `TestSistemKost` mencakup:

1. **Validasi dan enkapsulasi:** memeriksa bahwa beberapa nominal negatif, seperti harga kamar, biaya VIP, nominal biaya, dan uang tunai, ditolak.
2. **Dynamic dispatch kamar:** memeriksa harga dan fasilitas yang dihasilkan oleh tipe kamar berbeda.
3. **Pendaftaran:** memeriksa data awal, keberhasilan pendaftaran ke kamar tersedia, perubahan status kamar, dan penolakan kamar terisi.
4. **Tagihan dan composition:** memeriksa detail biaya, salinan list detail, serta perhitungan total.
5. **Strategy pembayaran:** memeriksa uang tunai yang kurang/cukup, pembayaran transfer, perubahan status lunas, dan penolakan pembayaran ulang.

**Hasil eksekusi saat dokumentasi ini disusun:** kompilasi berhasil dan pengujian menghasilkan **27 PASS, 0 FAIL**.

Contoh hasil nominal yang diuji:

- Kamar VIP `V201`: Rp1.200.000 + Rp350.000 = Rp1.550.000.
- Ditambah listrik Rp150.000 dan air Rp50.000, total tagihan menjadi Rp1.750.000.
- Kamar reguler `R101` Rp750.000 ditambah listrik Rp100.000 menghasilkan tagihan Rp850.000.

---

## 10. Batasan dan Pengembangan

### 10.1 Batasan saat ini

- Data disimpan dalam memori, sehingga tidak bertahan setelah aplikasi ditutup.
- Aplikasi hanya berinteraksi melalui console, belum memiliki antarmuka grafis atau web.
- Transfer bank merupakan simulasi: program tidak mengecek status transaksi eksternal.
- Notifikasi hanya dicetak ke console, bukan dikirim melalui SMS, email, atau aplikasi pesan.
- Informasi bulan dan tanggal direpresentasikan sebagai `String`; validasi kalender belum dilakukan.
- Nilai uang direpresentasikan sebagai `double`, sehingga belum memakai tipe khusus untuk perhitungan uang dengan presisi desimal.
- Data awal dibentuk langsung di konstruktor `KostManager`, bukan dimuat dari konfigurasi atau basis data.

### 10.2 Pengembangan yang dapat dilakukan

- Menyimpan data secara permanen menggunakan basis data.
- Menggunakan `BigDecimal` untuk perhitungan uang.
- Memvalidasi tanggal dan bulan menggunakan API tanggal Java.
- Menambahkan metode pembayaran baru dengan mengimplementasikan `MetodePembayaran`.
- Memisahkan implementasi notifikasi agar dapat dipilih atau dikonfigurasi dari luar `KostManager`.
- Menambahkan pencatatan riwayat transaksi dan laporan.
- Menambahkan pengujian menggunakan framework seperti JUnit jika proyek dikembangkan lebih lanjut.

---

## 11. Kesimpulan

Sistem Manajemen Kost / Kontrakan memodelkan proses dasar penyewaan kamar menggunakan kelas Java yang memiliki tanggung jawab berbeda. Kelas `Kamar` dan subclass-nya menunjukkan inheritance serta polimorfisme; `Tagihan` mengelola rincian biaya; sementara `KostManager` mengoordinasikan proses bisnis.

Strategy Pattern digunakan pada pembayaran agar logika bisnis dapat memproses berbagai implementasi melalui interface `MetodePembayaran`. Program juga menerapkan enkapsulasi dan abstraksi, serta memperlihatkan relasi UML seperti association, aggregation, composition, inheritance, realization, dan dependency.

Implementasi ini sesuai sebagai simulasi dan bahan pembelajaran PBO. Untuk penggunaan nyata, sistem masih memerlukan penyimpanan permanen, validasi transaksi, dan integrasi layanan eksternal.

---

## Catatan ekspor ke PDF

1. Lengkapi identitas pada halaman awal.
2. Buka file Markdown ini pada editor yang dapat merender Mermaid.
3. Pastikan diagram class dan sequence tampil sebelum ekspor. Jika alat ekspor tidak merender Mermaid, ekspor diagram dari Mermaid Live Editor sebagai gambar, lalu sisipkan gambar tersebut ke dokumen.
4. Periksa pemenggalan tabel, diagram, dan halaman judul pada pratinjau cetak.
5. Ekspor atau cetak dokumen ke PDF menggunakan fitur yang tersedia pada editor.
