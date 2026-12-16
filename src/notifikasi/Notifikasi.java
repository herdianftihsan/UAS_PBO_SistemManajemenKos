package notifikasi;

// [ABSTRACTION] Interface kontrak pengiriman notifikasi ke penghuni
public interface Notifikasi {
    void kirim(String namaPenerima, String pesan);
}
