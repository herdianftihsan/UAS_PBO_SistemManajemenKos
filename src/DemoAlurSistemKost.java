import model.DetailBiaya;
import model.KontrakSewa;
import model.Tagihan;
import pembayaran.BayarTransfer;
import service.KostManager;

public class DemoAlurSistemKost {
    public static void main(String[] args) {
        KostManager manager = new KostManager();

        System.out.println("==============================================");
        System.out.println(" DEMO ALUR SISTEM MANAJEMEN KOST ");
        System.out.println("==============================================\n");

        System.out.println("--- 1. Melihat daftar kamar ---");
        manager.tampilkanDaftarKamar();

        System.out.println("\n--- 2. Mendaftarkan penghuni ke kamar tersedia ---");
        KontrakSewa kontrak = manager.daftarPenghuniBaru(
                "P002", "Siti Aminah", "085611223344",
                "V201", "K002", "02-12-2026");
        if (kontrak == null) {
            throw new IllegalStateException("Demo gagal: pendaftaran penghuni tidak berhasil.");
        }

        System.out.println("\n--- 3. Menolak pendaftaran ke kamar yang sudah terisi ---");
        manager.daftarPenghuniBaru(
                "P003", "Rina Putri", "081234567899",
                "V201", "K003", "03-12-2026");

        System.out.println("\n--- 4. Membuat tagihan dan mengirim pengingat ---");
        Tagihan tagihan = manager.buatTagihan("T002", kontrak.getIdKontrak(), "Desember 2026");
        if (tagihan == null) {
            throw new IllegalStateException("Demo gagal: tagihan tidak berhasil dibuat.");
        }
        tagihan.tambahBiaya("Listrik", 150000);
        tagihan.tambahBiaya("Air", 50000);

        System.out.println("Rincian tagihan:");
        System.out.println("- Sewa kamar: Rp"
                + String.format("%.0f", kontrak.getKamar().hitungBiayaSewa()));
        for (DetailBiaya detail : tagihan.getDaftarDetailBiaya()) {
            System.out.println("- " + detail.getNamaKomponen() + ": Rp"
                    + String.format("%.0f", detail.getNominal()));
        }
        System.out.println("Total: Rp" + String.format("%.0f", tagihan.hitungTotalTagihan()));
        manager.kirimNotifikasiTagihan(tagihan);

        System.out.println("\n--- 5. Membayar tagihan melalui transfer ---");
        boolean pembayaranBerhasil = manager.prosesPembayaranTagihan(
                tagihan.getIdTagihan(), new BayarTransfer("BCA", "8899001122"));
        if (!pembayaranBerhasil) {
            throw new IllegalStateException("Demo gagal: pembayaran tidak berhasil.");
        }

        System.out.println("\n--- 6. Melihat status akhir kontrak dan tagihan ---");
        manager.tampilkanDaftarKontrak();
        manager.tampilkanDaftarTagihan();
        System.out.println("\nDemo alur selesai.");
    }
}
