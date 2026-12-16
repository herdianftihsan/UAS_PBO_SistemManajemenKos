package notifikasi;

// [POLYMORPHISM] Implementasi notifikasi pengingat tagihan bulanan
public class NotifikasiTagihan implements Notifikasi {
    @Override
    public void kirim(String namaPenerima, String pesan) {
        System.out.println("[NOTIFIKASI TAGIHAN] Kepada Yth. " + namaPenerima + ": " + pesan);
    }
}
