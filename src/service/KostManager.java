package service;

import java.util.ArrayList;
import model.Kamar;
import model.KamarReguler;
import model.KamarVIP;
import model.KontrakSewa;
import model.Penghuni;
import model.Tagihan;
import notifikasi.Notifikasi;
import notifikasi.NotifikasiLunas;
import notifikasi.NotifikasiTagihan;
import pembayaran.MetodePembayaran;

public class KostManager {
    // [AGGREGATION] KostManager menampung koleksi objek model yang dapat berdiri terpisah
    private ArrayList<Kamar> daftarKamar;
    private ArrayList<Penghuni> daftarPenghuni;
    private ArrayList<KontrakSewa> daftarKontrak;
    private ArrayList<Tagihan> daftarTagihan;

    public KostManager() {
        this.daftarKamar = new ArrayList<Kamar>();
        this.daftarPenghuni = new ArrayList<Penghuni>();
        this.daftarKontrak = new ArrayList<KontrakSewa>();
        this.daftarTagihan = new ArrayList<Tagihan>();
        inisialisasiDataAwal();
    }

    private void inisialisasiDataAwal() {
        // Data awal: 2 KamarReguler, 2 KamarVIP, 1 Penghuni, dan 1 Kontrak aktif
        Kamar reguler1 = new KamarReguler("R101", 750000);
        Kamar reguler2 = new KamarReguler("R102", 800000);
        Kamar vip1 = new KamarVIP("V201", 1200000, 350000);
        Kamar vip2 = new KamarVIP("V202", 1300000, 400000);

        daftarKamar.add(reguler1);
        daftarKamar.add(reguler2);
        daftarKamar.add(vip1);
        daftarKamar.add(vip2);

        Penghuni penghuniAwal = new Penghuni("P001", "Budi Santoso", "081234567890");
        daftarPenghuni.add(penghuniAwal);

        reguler1.setTersedia(false);
        KontrakSewa kontrakAwal = new KontrakSewa("K001", penghuniAwal, reguler1, "01-12-2025");
        daftarKontrak.add(kontrakAwal);
    }

    public ArrayList<Kamar> getDaftarKamar() {
        return new ArrayList<Kamar>(daftarKamar);
    }

    public ArrayList<Penghuni> getDaftarPenghuni() {
        return new ArrayList<Penghuni>(daftarPenghuni);
    }

    public ArrayList<KontrakSewa> getDaftarKontrak() {
        return new ArrayList<KontrakSewa>(daftarKontrak);
    }

    public ArrayList<Tagihan> getDaftarTagihan() {
        return new ArrayList<Tagihan>(daftarTagihan);
    }

    public Kamar cariKamar(String nomorKamar) {
        if (nomorKamar == null) {
            return null;
        }
        for (Kamar kamar : daftarKamar) {
            if (kamar.getNomorKamar().equalsIgnoreCase(nomorKamar.trim())) {
                return kamar;
            }
        }
        return null;
    }

    public KontrakSewa cariKontrak(String idKontrak) {
        if (idKontrak == null) {
            return null;
        }
        for (KontrakSewa kontrak : daftarKontrak) {
            if (kontrak.getIdKontrak().equalsIgnoreCase(idKontrak.trim())) {
                return kontrak;
            }
        }
        return null;
    }

    public Tagihan cariTagihan(String idTagihan) {
        if (idTagihan == null) {
            return null;
        }
        for (Tagihan tagihan : daftarTagihan) {
            if (tagihan.getIdTagihan().equalsIgnoreCase(idTagihan.trim())) {
                return tagihan;
            }
        }
        return null;
    }

    private Penghuni cariPenghuni(String idPenghuni) {
        if (idPenghuni == null) {
            return null;
        }
        for (Penghuni penghuni : daftarPenghuni) {
            if (penghuni.getIdPenghuni().equalsIgnoreCase(idPenghuni.trim())) {
                return penghuni;
            }
        }
        return null;
    }

    // ALUR 1A: Cek daftar seluruh kamar menggunakan Dynamic Dispatch
    public void tampilkanDaftarKamar() {
        System.out.println("=== DAFTAR KAMAR KOST ===");
        for (Kamar kamar : daftarKamar) {
            String status;
            if (kamar.isTersedia()) {
                status = "Tersedia";
            } else {
                status = "Terisi";
            }
            // [POLYMORPHISM - DYNAMIC DISPATCH] Java memanggil hitungBiayaSewa() dan getFasilitas() sesuai class asli
            double biayaSewa = kamar.hitungBiayaSewa();
            String fasilitas = kamar.getFasilitas();
            System.out.println("Nomor: " + kamar.getNomorKamar()
                    + " | Tipe: " + kamar.getClass().getSimpleName()
                    + " | Status: " + status
                    + " | Sewa: Rp" + String.format("%.0f", biayaSewa)
                    + " | Fasilitas: " + fasilitas);
        }
    }

    // ALUR 1B: Pendaftaran penghuni baru ke kamar yang masih tersedia
    public KontrakSewa daftarPenghuniBaru(String idPenghuni, String nama, String noHp,
                                           String nomorKamar, String idKontrak, String tanggalMasuk) {
        Kamar kamarDipilih = cariKamar(nomorKamar);
        if (kamarDipilih == null) {
            System.out.println("Gagal: Kamar " + nomorKamar + " tidak ditemukan.");
            return null;
        }
        if (!kamarDipilih.isTersedia()) {
            System.out.println("Gagal: Kamar " + nomorKamar + " sudah terisi.");
            return null;
        }
        if (cariPenghuni(idPenghuni) != null) {
            System.out.println("Gagal: ID Penghuni " + idPenghuni + " sudah terdaftar.");
            return null;
        }
        if (cariKontrak(idKontrak) != null) {
            System.out.println("Gagal: ID Kontrak " + idKontrak + " sudah digunakan.");
            return null;
        }

        Penghuni penghuniBaru = new Penghuni(idPenghuni, nama, noHp);
        KontrakSewa kontrakBaru = new KontrakSewa(idKontrak, penghuniBaru, kamarDipilih, tanggalMasuk);

        kamarDipilih.setTersedia(false);
        daftarPenghuni.add(penghuniBaru);
        daftarKontrak.add(kontrakBaru);

        System.out.println("Berhasil mendaftarkan " + penghuniBaru.getNama()
                + " ke kamar " + kamarDipilih.getNomorKamar()
                + " (Kontrak: " + kontrakBaru.getIdKontrak() + ").");
        return kontrakBaru;
    }

    // ALUR 2A: Pembuatan tagihan bulanan untuk kontrak aktif
    public Tagihan buatTagihan(String idTagihan, String idKontrak, String bulan) {
        if (cariTagihan(idTagihan) != null) {
            System.out.println("Gagal: ID Tagihan " + idTagihan + " sudah ada.");
            return null;
        }

        KontrakSewa kontrak = cariKontrak(idKontrak);
        if (kontrak == null) {
            System.out.println("Gagal: Kontrak " + idKontrak + " tidak ditemukan.");
            return null;
        }
        if (!kontrak.isAktif()) {
            System.out.println("Gagal: Kontrak " + idKontrak + " sudah tidak aktif.");
            return null;
        }

        Tagihan tagihanBaru = new Tagihan(idTagihan, kontrak, bulan);
        daftarTagihan.add(tagihanBaru);
        return tagihanBaru;
    }

    // ALUR 2B: Mengirim pengingat tagihan via NotifikasiTagihan
    public void kirimNotifikasiTagihan(Tagihan tagihan) {
        if (tagihan == null) {
            System.out.println("Tagihan tidak boleh null.");
            return;
        }
        // [DEPENDENCY] KostManager memakai interface Notifikasi & NotifikasiTagihan sebagai objek lokal
        Notifikasi notifikasi = new NotifikasiTagihan();
        String namaPenghuni = tagihan.getKontrak().getPenghuni().getNama();
        String pesan = "Tagihan " + tagihan.getIdTagihan()
                + " bulan " + tagihan.getBulan()
                + " untuk kamar " + tagihan.getKontrak().getKamar().getNomorKamar()
                + " sebesar Rp" + String.format("%.0f", tagihan.hitungTotalTagihan())
                + " telah terbit.";
        notifikasi.kirim(namaPenghuni, pesan);
    }

    // ALUR 3: Pembayaran tagihan menggunakan Strategy Pattern (MetodePembayaran) & NotifikasiLunas
    public boolean prosesPembayaranTagihan(String idTagihan, MetodePembayaran metodePembayaran) {
        if (metodePembayaran == null) {
            System.out.println("Gagal: Metode pembayaran belum dipilih.");
            return false;
        }

        Tagihan tagihan = cariTagihan(idTagihan);
        if (tagihan == null) {
            System.out.println("Gagal: Tagihan " + idTagihan + " tidak ditemukan.");
            return false;
        }
        if (tagihan.isLunas()) {
            System.out.println("Info: Tagihan " + idTagihan + " sudah berstatus lunas.");
            return false;
        }

        double totalBayar = tagihan.hitungTotalTagihan();
        System.out.println("Memproses pembayaran tagihan " + tagihan.getIdTagihan()
                + " dengan metode " + metodePembayaran.getNamaMetode() + "...");

        // [STRATEGY PATTERN & DEPENDENCY] KostManager tidak terikat pada 1 jenis pembayaran tertentu
        boolean pembayaranSukses = metodePembayaran.prosesBayar(totalBayar);
        if (pembayaranSukses) {
            tagihan.setLunas(true);

            // [DEPENDENCY] Menggunakan NotifikasiLunas setelah pembayaran berhasil
            Notifikasi notifikasi = new NotifikasiLunas();
            String namaPenghuni = tagihan.getKontrak().getPenghuni().getNama();
            String pesan = "Pembayaran tagihan " + tagihan.getIdTagihan()
                    + " bulan " + tagihan.getBulan()
                    + " sebesar Rp" + String.format("%.0f", totalBayar)
                    + " via " + metodePembayaran.getNamaMetode() + " telah LUNAS.";
            notifikasi.kirim(namaPenghuni, pesan);
            return true;
        }

        return false;
    }

    public void tampilkanDaftarKontrak() {
        System.out.println("=== DAFTAR KONTRAK SEWA ===");
        if (daftarKontrak.isEmpty()) {
            System.out.println("(Belum ada kontrak sewa)");
            return;
        }
        for (KontrakSewa kontrak : daftarKontrak) {
            String status;
            if (kontrak.isAktif()) {
                status = "Aktif";
            } else {
                status = "Tidak Aktif";
            }
            System.out.println("ID: " + kontrak.getIdKontrak()
                    + " | Penghuni: " + kontrak.getPenghuni().getNama()
                    + " (" + kontrak.getPenghuni().getNoHp() + ")"
                    + " | Kamar: " + kontrak.getKamar().getNomorKamar()
                    + " | Masuk: " + kontrak.getTanggalMasuk()
                    + " | Status: " + status);
        }
    }

    public void tampilkanDaftarTagihan() {
        System.out.println("=== DAFTAR TAGIHAN ===");
        if (daftarTagihan.isEmpty()) {
            System.out.println("(Belum ada tagihan)");
            return;
        }
        for (Tagihan tagihan : daftarTagihan) {
            String status;
            if (tagihan.isLunas()) {
                status = "LUNAS";
            } else {
                status = "BELUM LUNAS";
            }
            System.out.println("ID: " + tagihan.getIdTagihan()
                    + " | Kontrak: " + tagihan.getKontrak().getIdKontrak()
                    + " (" + tagihan.getKontrak().getPenghuni().getNama() + ")"
                    + " | Bulan: " + tagihan.getBulan()
                    + " | Total: Rp" + String.format("%.0f", tagihan.hitungTotalTagihan())
                    + " | Status: " + status);
        }
    }
}
