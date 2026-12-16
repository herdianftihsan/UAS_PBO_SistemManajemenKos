import java.util.ArrayList;
import java.util.Scanner;
import model.DetailBiaya;
import model.Kamar;
import model.KamarReguler;
import model.KamarVIP;
import model.Tagihan;
import notifikasi.Notifikasi;
import notifikasi.NotifikasiLunas;
import notifikasi.NotifikasiTagihan;
import pembayaran.BayarTransfer;
import pembayaran.BayarTunai;
import pembayaran.MetodePembayaran;
import service.KostManager;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        KostManager manager = new KostManager();
        boolean berjalan = true;

        System.out.println("====================================================");
        System.out.println("   SISTEM MANAJEMEN KOST / KONTRAKAN (PBO - UAS)    ");
        System.out.println("====================================================");

        while (berjalan) {
            tampilkanMenu();
            int pilihan = bacaInt("Pilih menu: ");
            System.out.println();

            if (pilihan == 1) {
                manager.tampilkanDaftarKamar();
            } else if (pilihan == 2) {
                menuDaftarPenghuni(manager);
            } else if (pilihan == 3) {
                menuBuatTagihan(manager);
            } else if (pilihan == 4) {
                menuBayarTagihan(manager);
            } else if (pilihan == 5) {
                manager.tampilkanDaftarKontrak();
                System.out.println();
                manager.tampilkanDaftarTagihan();
            } else if (pilihan == 6) {
                demoPolymorphismDanStrategy();
            } else if (pilihan == 0) {
                System.out.println("Terima kasih. Program selesai.");
                berjalan = false;
            } else {
                System.out.println("Menu tidak valid. Silakan pilih angka 0 - 6.");
            }
            System.out.println();
        }
    }

    private static void tampilkanMenu() {
        System.out.println("------------------- MENU UTAMA -------------------");
        System.out.println("1. Cek Daftar Kamar (Alur 1 - Dynamic Dispatch)");
        System.out.println("2. Daftar Penghuni Baru ke Kamar (Alur 1)");
        System.out.println("3. Buat Tagihan Bulanan & Kirim Notifikasi (Alur 2)");
        System.out.println("4. Bayar Tagihan & Kirim Notifikasi Lunas (Alur 3)");
        System.out.println("5. Lihat Daftar Kontrak & Tagihan");
        System.out.println("6. Demo Polymorphism & Strategy Pattern");
        System.out.println("0. Keluar");
        System.out.println("--------------------------------------------------");
    }

    private static void menuDaftarPenghuni(KostManager manager) {
        manager.tampilkanDaftarKamar();
        System.out.println();

        String nomorKamar = bacaTeks("Masukkan Nomor Kamar yang dipilih: ");
        String idPenghuni = bacaTeks("Masukkan ID Penghuni (misal P002): ");
        String nama = bacaTeks("Masukkan Nama Penghuni: ");
        String noHp = bacaTeks("Masukkan No. HP: ");
        String idKontrak = bacaTeks("Masukkan ID Kontrak (misal K002): ");
        String tanggalMasuk = bacaTeks("Masukkan Tanggal Masuk (misal 02-12-2026): ");

        try {
            manager.daftarPenghuniBaru(idPenghuni, nama, noHp, nomorKamar, idKontrak, tanggalMasuk);
        } catch (IllegalArgumentException e) {
            System.out.println("Input tidak valid: " + e.getMessage());
        }
    }

    private static void menuBuatTagihan(KostManager manager) {
        manager.tampilkanDaftarKontrak();
        System.out.println();

        String idKontrak = bacaTeks("Masukkan ID Kontrak aktif: ");
        String idTagihan = bacaTeks("Masukkan ID Tagihan baru (misal T001): ");
        String bulan = bacaTeks("Masukkan Bulan Tagihan (misal Desember 2026): ");

        try {
            Tagihan tagihan = manager.buatTagihan(idTagihan, idKontrak, bulan);
            if (tagihan == null) {
                return;
            }

            boolean tambahLagi = true;
            while (tambahLagi) {
                String jawab = bacaTeks("Tambah komponen biaya lain seperti Listrik/Air/Denda? (y/n): ");
                if (jawab.equalsIgnoreCase("y")) {
                    String namaKomponen = bacaTeks("Nama komponen biaya: ");
                    double nominal = bacaDouble("Nominal biaya (Rp): ");
                    tagihan.tambahBiaya(namaKomponen, nominal);
                    System.out.println("Komponen '" + namaKomponen + "' ditambahkan.");
                } else {
                    tambahLagi = false;
                }
            }

            System.out.println();
            System.out.println("Rincian Tagihan " + tagihan.getIdTagihan() + ":");
            System.out.println("- Sewa Kamar (" + tagihan.getKontrak().getKamar().getNomorKamar() + "): Rp"
                    + String.format("%.0f", tagihan.getKontrak().getKamar().hitungBiayaSewa()));
            for (DetailBiaya detail : tagihan.getDaftarDetailBiaya()) {
                System.out.println("- " + detail.getNamaKomponen() + ": Rp"
                        + String.format("%.0f", detail.getNominal()));
            }
            System.out.println("Total Tagihan: Rp" + String.format("%.0f", tagihan.hitungTotalTagihan()));

            manager.kirimNotifikasiTagihan(tagihan);
        } catch (IllegalArgumentException e) {
            System.out.println("Input tidak valid: " + e.getMessage());
        }
    }

    private static void menuBayarTagihan(KostManager manager) {
        manager.tampilkanDaftarTagihan();
        if (manager.getDaftarTagihan().isEmpty()) {
            System.out.println("Silakan buat tagihan terlebih dahulu melalui menu 3.");
            return;
        }
        System.out.println();

        String idTagihan = bacaTeks("Masukkan ID Tagihan yang akan dibayar: ");
        Tagihan tagihan = manager.cariTagihan(idTagihan);
        if (tagihan == null) {
            System.out.println("Tagihan tidak ditemukan.");
            return;
        }
        if (tagihan.isLunas()) {
            System.out.println("Tagihan tersebut sudah lunas.");
            return;
        }

        System.out.println("Total yang harus dibayar: Rp" + String.format("%.0f", tagihan.hitungTotalTagihan()));
        System.out.println("Pilih Metode Pembayaran:");
        System.out.println("1. Tunai");
        System.out.println("2. Transfer Bank");
        int pilihMetode = bacaInt("Pilihan (1/2): ");

        // [STRATEGY PATTERN] Memilih implementasi MetodePembayaran saat runtime
        MetodePembayaran metode = null;
        try {
            if (pilihMetode == 1) {
                double uang = bacaDouble("Masukkan uang diberikan (Rp): ");
                metode = new BayarTunai(uang);
            } else if (pilihMetode == 2) {
                String bank = bacaTeks("Masukkan nama bank (misal BCA): ");
                String rekening = bacaTeks("Masukkan nomor rekening: ");
                metode = new BayarTransfer(bank, rekening);
            } else {
                System.out.println("Pilihan metode pembayaran tidak valid.");
                return;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Input tidak valid: " + e.getMessage());
            return;
        }

        manager.prosesPembayaranTagihan(idTagihan, metode);
    }

    private static void demoPolymorphismDanStrategy() {
        System.out.println("=== DEMO 1: POLYMORPHISM & DYNAMIC DISPATCH (KAMAR) ===");
        ArrayList<Kamar> daftarDemo = new ArrayList<Kamar>();
        daftarDemo.add(new KamarReguler("DEMO-R1", 750000));
        daftarDemo.add(new KamarVIP("DEMO-V1", 1200000, 350000));

        for (Kamar kamar : daftarDemo) {
            // [POLYMORPHISM - DYNAMIC DISPATCH] Tipe referensi Kamar memanggil method milik subclass
            System.out.println(kamar.getInfoSingkat());
        }

        System.out.println();
        System.out.println("=== DEMO 2: STRATEGY PATTERN (METODE PEMBAYARAN) ===");
        double contohTagihan = 1550000;

        // [STRATEGY PATTERN] Referensi interface MetodePembayaran dapat berganti strategi secara fleksibel
        MetodePembayaran strategiPembayaran;

        strategiPembayaran = new BayarTunai(2000000);
        System.out.println("Strategi aktif: " + strategiPembayaran.getNamaMetode());
        strategiPembayaran.prosesBayar(contohTagihan);

        System.out.println();
        strategiPembayaran = new BayarTransfer("Mandiri", "137000998877");
        System.out.println("Strategi aktif: " + strategiPembayaran.getNamaMetode());
        strategiPembayaran.prosesBayar(contohTagihan);

        System.out.println();
        System.out.println("=== DEMO 3: POLYMORPHISM INTERFACE NOTIFIKASI ===");
        Notifikasi notif1 = new NotifikasiTagihan();
        Notifikasi notif2 = new NotifikasiLunas();
        notif1.kirim("Andi", "Demo pengingat tagihan Rp1550000.");
        notif2.kirim("Andi", "Demo konfirmasi pembayaran lunas Rp1550000.");
    }

    private static String bacaTeks(String label) {
        System.out.print(label);
        return scanner.nextLine().trim();
    }

    private static int bacaInt(String label) {
        while (true) {
            System.out.print(label);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka bulat yang valid.");
            }
        }
    }

    private static double bacaDouble(String label) {
        while (true) {
            System.out.print(label);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka nominal yang valid.");
            }
        }
    }
}
