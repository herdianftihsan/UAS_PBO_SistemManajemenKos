# UML Class Diagram — Sistem Manajemen Kost / Kontrakan

Diagram berikut memodelkan seluruh **13 class** dan **2 interface** beserta relasi OOP di dalam proyek:

- `<|--` : **Inheritance** (`KamarReguler`, `KamarVIP` mewarisi `Kamar`)
- `<|..` : **Realization / Implements** (`BayarTunai`, `BayarTransfer` mengimplementasikan `MetodePembayaran`; `NotifikasiTagihan`, `NotifikasiLunas` mengimplementasikan `Notifikasi`)
- `*--` : **Composition** (`Tagihan` memiliki siklus hidup penuh terhadap `DetailBiaya`)
- `o--` : **Aggregation** (`KostManager` menampung koleksi `Kamar`, `Penghuni`, `KontrakSewa`, `Tagihan`)
- `-->` : **Association** (`KontrakSewa` berasosiasi dengan `Penghuni` dan `Kamar`; `Tagihan` berasosiasi dengan `KontrakSewa`)
- `..>` : **Dependency** (`KostManager` dan `Main` bergantung pada `MetodePembayaran` dan `Notifikasi`)

```mermaid
classDiagram
    class Kamar {
        <<abstract>>
        -nomorKamar: String
        -hargaDasar: double
        -tersedia: boolean
        +Kamar(nomorKamar: String, hargaDasar: double)
        +getNomorKamar() String
        +setNomorKamar(nomorKamar: String) void
        +getHargaDasar() double
        +setHargaDasar(hargaDasar: double) void
        +isTersedia() boolean
        +setTersedia(tersedia: boolean) void
        +hitungBiayaSewa()* double
        +getFasilitas()* String
        +getInfoSingkat() String
    }

    class KamarReguler {
        +KamarReguler(nomorKamar: String, hargaDasar: double)
        +hitungBiayaSewa() double
        +getFasilitas() String
    }

    class KamarVIP {
        -biayaFasilitasTambahan: double
        +KamarVIP(nomorKamar: String, hargaDasar: double, biayaFasilitasTambahan: double)
        +getBiayaFasilitasTambahan() double
        +setBiayaFasilitasTambahan(biayaFasilitasTambahan: double) void
        +hitungBiayaSewa() double
        +getFasilitas() String
    }

    class Penghuni {
        -idPenghuni: String
        -nama: String
        -noHp: String
        +Penghuni(idPenghuni: String, nama: String, noHp: String)
        +getIdPenghuni() String
        +setIdPenghuni(idPenghuni: String) void
        +getNama() String
        +setNama(nama: String) void
        +getNoHp() String
        +setNoHp(noHp: String) void
    }

    class DetailBiaya {
        -namaKomponen: String
        -nominal: double
        +DetailBiaya(namaKomponen: String, nominal: double)
        +getNamaKomponen() String
        +setNamaKomponen(namaKomponen: String) void
        +getNominal() double
        +setNominal(nominal: double) void
    }

    class KontrakSewa {
        -idKontrak: String
        -penghuni: Penghuni
        -kamar: Kamar
        -tanggalMasuk: String
        -aktif: boolean
        +KontrakSewa(idKontrak: String, penghuni: Penghuni, kamar: Kamar, tanggalMasuk: String)
        +getIdKontrak() String
        +setIdKontrak(idKontrak: String) void
        +getPenghuni() Penghuni
        +setPenghuni(penghuni: Penghuni) void
        +getKamar() Kamar
        +setKamar(kamar: Kamar) void
        +getTanggalMasuk() String
        +setTanggalMasuk(tanggalMasuk: String) void
        +isAktif() boolean
        +setAktif(aktif: boolean) void
    }

    class Tagihan {
        -idTagihan: String
        -kontrak: KontrakSewa
        -bulan: String
        -daftarDetailBiaya: ArrayList~DetailBiaya~
        -lunas: boolean
        +Tagihan(idTagihan: String, kontrak: KontrakSewa, bulan: String)
        +getIdTagihan() String
        +setIdTagihan(idTagihan: String) void
        +getKontrak() KontrakSewa
        +setKontrak(kontrak: KontrakSewa) void
        +getBulan() String
        +setBulan(bulan: String) void
        +isLunas() boolean
        +setLunas(lunas: boolean) void
        +getDaftarDetailBiaya() ArrayList~DetailBiaya~
        +tambahBiaya(namaKomponen: String, nominal: double) void
        +hitungTotalTagihan() double
    }

    class MetodePembayaran {
        <<interface>>
        +prosesBayar(totalBayar: double) boolean
        +getNamaMetode() String
    }

    class BayarTunai {
        -uangDiberikan: double
        +BayarTunai(uangDiberikan: double)
        +getUangDiberikan() double
        +setUangDiberikan(uangDiberikan: double) void
        +prosesBayar(totalBayar: double) boolean
        +getNamaMetode() String
    }

    class BayarTransfer {
        -namaBank: String
        -nomorRekening: String
        +BayarTransfer(namaBank: String, nomorRekening: String)
        +getNamaBank() String
        +setNamaBank(namaBank: String) void
        +getNomorRekening() String
        +setNomorRekening(nomorRekening: String) void
        +prosesBayar(totalBayar: double) boolean
        +getNamaMetode() String
    }

    class Notifikasi {
        <<interface>>
        +kirim(namaPenerima: String, pesan: String) void
    }

    class NotifikasiTagihan {
        +kirim(namaPenerima: String, pesan: String) void
    }

    class NotifikasiLunas {
        +kirim(namaPenerima: String, pesan: String) void
    }

    class KostManager {
        -daftarKamar: ArrayList~Kamar~
        -daftarPenghuni: ArrayList~Penghuni~
        -daftarKontrak: ArrayList~KontrakSewa~
        -daftarTagihan: ArrayList~Tagihan~
        +KostManager()
        +getDaftarKamar() ArrayList~Kamar~
        +getDaftarPenghuni() ArrayList~Penghuni~
        +getDaftarKontrak() ArrayList~KontrakSewa~
        +getDaftarTagihan() ArrayList~Tagihan~
        +cariKamar(nomorKamar: String) Kamar
        +cariKontrak(idKontrak: String) KontrakSewa
        +cariTagihan(idTagihan: String) Tagihan
        +tampilkanDaftarKamar() void
        +daftarPenghuniBaru(idPenghuni: String, nama: String, noHp: String, nomorKamar: String, idKontrak: String, tanggalMasuk: String) KontrakSewa
        +buatTagihan(idTagihan: String, idKontrak: String, bulan: String) Tagihan
        +kirimNotifikasiTagihan(tagihan: Tagihan) void
        +prosesPembayaranTagihan(idTagihan: String, metodePembayaran: MetodePembayaran) boolean
        +tampilkanDaftarKontrak() void
        +tampilkanDaftarTagihan() void
    }

    class Main {
        -scanner: Scanner
        +main(args: String[]) void
    }

    %% Inheritance
    Kamar <|-- KamarReguler
    Kamar <|-- KamarVIP

    %% Realization
    MetodePembayaran <|.. BayarTunai
    MetodePembayaran <|.. BayarTransfer
    Notifikasi <|.. NotifikasiTagihan
    Notifikasi <|.. NotifikasiLunas

    %% Association
    KontrakSewa --> Penghuni
    KontrakSewa --> Kamar
    Tagihan --> KontrakSewa

    %% Composition
    Tagihan *-- DetailBiaya

    %% Aggregation
    KostManager o-- Kamar
    KostManager o-- Penghuni
    KostManager o-- KontrakSewa
    KostManager o-- Tagihan

    %% Dependency
    KostManager ..> MetodePembayaran
    KostManager ..> Notifikasi
    KostManager ..> NotifikasiTagihan
    KostManager ..> NotifikasiLunas
    Main ..> KostManager
    Main ..> MetodePembayaran
    Main ..> BayarTunai
    Main ..> BayarTransfer
    Main ..> Notifikasi
    Main ..> NotifikasiTagihan
    Main ..> NotifikasiLunas
```
