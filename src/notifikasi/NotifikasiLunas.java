package notifikasi;

// [POLYMORPHISM] Implementasi notifikasi bukti pembayaran lunas
public class NotifikasiLunas implements Notifikasi {
    @Override
    public void kirim(String namaPenerima, String pesan) {
        System.out.println("[NOTIFIKASI LUNAS] Kepada Yth. " + namaPenerima + ": " + pesan);
    }
}
