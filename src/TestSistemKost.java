import java.util.ArrayList;
import model.DetailBiaya;
import model.Kamar;
import model.KamarReguler;
import model.KamarVIP;
import model.KontrakSewa;
import model.Tagihan;
import pembayaran.BayarTransfer;
import pembayaran.BayarTunai;
import pembayaran.MetodePembayaran;
import service.KostManager;

public class TestSistemKost {
    private static int jumlahPass = 0;
    private static int jumlahFail = 0;

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("     PENGUJIAN SISTEM MANAJEMEN KOST      ");
        System.out.println("==========================================\n");

        ujiEnkapsulasiDanValidasi();
        ujiDynamicDispatchKamar();
        ujiAlurSatuDataAwalDanDaftarPenghuni();
        ujiCompositionDetailBiayaDanTagihan();
        ujiStrategyPembayaranTunaiDanTransfer();

        System.out.println("\n==========================================");
        System.out.println("RINGKASAN: PASS = " + jumlahPass + ", FAIL = " + jumlahFail);
        System.out.println("==========================================");

        if (jumlahFail > 0) {
            System.exit(1);
        }
    }

    private static void cek(String namaUji, boolean kondisi) {
        if (kondisi) {
            jumlahPass++;
            System.out.println("[PASS] " + namaUji);
        } else {
            jumlahFail++;
            System.out.println("[FAIL] " + namaUji);
        }
    }

    private static void ujiEnkapsulasiDanValidasi() {
        System.out.println("--- 1. Uji Enkapsulasi & Validasi ---");

        boolean gagalHargaNegatif = false;
        try {
            new KamarReguler("R999", -500000);
        } catch (IllegalArgumentException e) {
            gagalHargaNegatif = true;
        }
        cek("Validasi harga dasar kamar negatif ditolak", gagalHargaNegatif);

        boolean gagalBiayaVipNegatif = false;
        try {
            new KamarVIP("V999", 1000000, -100000);
        } catch (IllegalArgumentException e) {
            gagalBiayaVipNegatif = true;
        }
        cek("Validasi biaya fasilitas VIP negatif ditolak", gagalBiayaVipNegatif);

        boolean gagalNominalNegatif = false;
        try {
            new DetailBiaya("Listrik", -25000);
        } catch (IllegalArgumentException e) {
            gagalNominalNegatif = true;
        }
        cek("Validasi nominal DetailBiaya negatif ditolak", gagalNominalNegatif);

        boolean gagalSetterNegatif = false;
        try {
            KamarReguler kamar = new KamarReguler("R900", 700000);
            kamar.setHargaDasar(-1);
        } catch (IllegalArgumentException e) {
            gagalSetterNegatif = true;
        }
        cek("Validasi setter harga dasar negatif ditolak", gagalSetterNegatif);

        boolean gagalTunaiNegatif = false;
        try {
            new BayarTunai(-10000);
        } catch (IllegalArgumentException e) {
            gagalTunaiNegatif = true;
        }
        cek("Validasi uang diberikan negatif pada BayarTunai ditolak", gagalTunaiNegatif);
        System.out.println();
    }

    private static void ujiDynamicDispatchKamar() {
        System.out.println("--- 2. Uji Dynamic Dispatch Harga Kamar & Fasilitas ---");
        Kamar kamarReguler = new KamarReguler("R10", 750000);
        Kamar kamarVip = new KamarVIP("V20", 1200000, 350000);

        cek("Dynamic Dispatch biaya sewa KamarReguler = 750000", kamarReguler.hitungBiayaSewa() == 750000);
        cek("Dynamic Dispatch biaya sewa KamarVIP = 1550000", kamarVip.hitungBiayaSewa() == 1550000);
        cek("Dynamic Dispatch fasilitas KamarReguler sesuai", kamarReguler.getFasilitas().contains("Kasur"));
        cek("Dynamic Dispatch fasilitas KamarVIP memuat AC", kamarVip.getFasilitas().contains("AC"));
        System.out.println();
    }

    private static void ujiAlurSatuDataAwalDanDaftarPenghuni() {
        System.out.println("--- 3. Uji Data Awal & Alur 1 Pendaftaran Penghuni ---");
        KostManager manager = new KostManager();

        int hitungReguler = 0;
        int hitungVip = 0;
        for (Kamar kamar : manager.getDaftarKamar()) {
            if (kamar instanceof KamarReguler) {
                hitungReguler++;
            } else if (kamar instanceof KamarVIP) {
                hitungVip++;
            }
        }
        cek("Data awal memiliki minimal 2 KamarReguler", hitungReguler >= 2);
        cek("Data awal memiliki minimal 2 KamarVIP", hitungVip >= 2);
        cek("Data awal memiliki minimal 1 Penghuni", manager.getDaftarPenghuni().size() >= 1);
        cek("Data awal memiliki minimal 1 Kontrak aktif",
                manager.getDaftarKontrak().size() >= 1 && manager.getDaftarKontrak().get(0).isAktif());

        Kamar kamarV201 = manager.cariKamar("V201");
        cek("Kamar V201 awalnya tersedia", kamarV201 != null && kamarV201.isTersedia());

        KontrakSewa kontrakBaru = manager.daftarPenghuniBaru(
                "P002", "Siti Aminah", "085611223344", "V201", "K002", "02-12-2026");
        cek("Pendaftaran penghuni baru ke V201 berhasil", kontrakBaru != null);
        cek("Status kamar V201 otomatis berubah menjadi tidak tersedia", !kamarV201.isTersedia());

        KontrakSewa kontrakGagal = manager.daftarPenghuniBaru(
                "P003", "Rina", "081999888777", "V201", "K003", "02-12-2026");
        cek("Pendaftaran ke kamar V201 yang sudah terisi ditolak", kontrakGagal == null);
        System.out.println();
    }

    private static void ujiCompositionDetailBiayaDanTagihan() {
        System.out.println("--- 4. Uji Composition DetailBiaya & Perhitungan Tagihan ---");
        KostManager manager = new KostManager();
        KontrakSewa kontrakVip = manager.daftarPenghuniBaru(
                "P002", "Dewi Lestari", "081355667788", "V201", "K002", "02-12-2026");

        Tagihan tagihan = manager.buatTagihan("T001", kontrakVip.getIdKontrak(), "Desember 2026");
        tagihan.tambahBiaya("Listrik", 150000);
        tagihan.tambahBiaya("Air", 50000);

        ArrayList<DetailBiaya> salinanDetail = tagihan.getDaftarDetailBiaya();
        cek("Tagihan memiliki 2 komponen DetailBiaya", salinanDetail.size() == 2);

        // Uji defensive copy agar list internal Tagihan tidak bisa dimodifikasi dari luar
        salinanDetail.clear();
        cek("Encapsulation list DetailBiaya terjaga (defensive copy)", tagihan.getDaftarDetailBiaya().size() == 2);

        // Kamar V201: 1200000 + 350000 = 1550000; Detail: 150000 + 50000 = 200000; Total = 1750000
        double total = tagihan.hitungTotalTagihan();
        cek("Total tagihan VIP + Listrik + Air = 1750000", total == 1750000);
        manager.kirimNotifikasiTagihan(tagihan);
        System.out.println();
    }

    private static void ujiStrategyPembayaranTunaiDanTransfer() {
        System.out.println("--- 5. Uji Strategy Pattern Pembayaran & Status Lunas ---");
        KostManager manager = new KostManager();

        // Kontrak awal K001 memakai KamarReguler R101 (sewa 750000)
        Tagihan tagihanTunai = manager.buatTagihan("T101", "K001", "Desember 2026");
        tagihanTunai.tambahBiaya("Listrik", 100000);
        // Total = 850000

        MetodePembayaran tunaiKurang = new BayarTunai(500000);
        boolean hasilKurang = manager.prosesPembayaranTagihan("T101", tunaiKurang);
        cek("BayarTunai dengan uang kurang (500000 < 850000) gagal", !hasilKurang);
        cek("Status tagihan tetap belum lunas saat pembayaran gagal", !tagihanTunai.isLunas());

        MetodePembayaran tunaiCukup = new BayarTunai(1000000);
        boolean hasilCukup = manager.prosesPembayaranTagihan("T101", tunaiCukup);
        cek("BayarTunai dengan uang cukup (1000000 >= 850000) berhasil", hasilCukup);
        cek("Status tagihan berubah menjadi lunas setelah BayarTunai berhasil", tagihanTunai.isLunas());

        boolean bayarUlang = manager.prosesPembayaranTagihan("T101", tunaiCukup);
        cek("Tagihan yang sudah lunas tidak bisa dibayar ulang", !bayarUlang);

        // Uji Transfer Bank pada kontrak kedua
        manager.daftarPenghuniBaru("P002", "Andi Pratama", "087712345678", "V202", "K002", "02-12-2026");
        Tagihan tagihanTransfer = manager.buatTagihan("T102", "K002", "Desember 2026");
        tagihanTransfer.tambahBiaya("Denda Keterlambatan", 50000);
        // Total = (1300000 + 400000) + 50000 = 1750000

        MetodePembayaran transfer = new BayarTransfer("BCA", "8899001122");
        boolean hasilTransfer = manager.prosesPembayaranTagihan("T102", transfer);
        cek("BayarTransfer berhasil memproses tagihan T102", hasilTransfer);
        cek("Status tagihan T102 berubah menjadi lunas", tagihanTransfer.isLunas());
        System.out.println();
    }
}
