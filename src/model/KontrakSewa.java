package model;

public class KontrakSewa {
    // [ENCAPSULATION] Seluruh atribut bersifat private
    private String idKontrak;
    // [ASSOCIATION] KontrakSewa terhubung ke objek Penghuni yang sudah ada
    private Penghuni penghuni;
    // [ASSOCIATION] KontrakSewa terhubung ke objek Kamar yang disewa
    private Kamar kamar;
    private String tanggalMasuk;
    private boolean aktif;

    public KontrakSewa(String idKontrak, Penghuni penghuni, Kamar kamar, String tanggalMasuk) {
        setIdKontrak(idKontrak);
        setPenghuni(penghuni);
        setKamar(kamar);
        setTanggalMasuk(tanggalMasuk);
        this.aktif = true;
    }

    public String getIdKontrak() {
        return idKontrak;
    }

    public void setIdKontrak(String idKontrak) {
        if (idKontrak == null || idKontrak.trim().isEmpty()) {
            throw new IllegalArgumentException("ID kontrak tidak boleh kosong.");
        }
        this.idKontrak = idKontrak.trim();
    }

    public Penghuni getPenghuni() {
        return penghuni;
    }

    public void setPenghuni(Penghuni penghuni) {
        if (penghuni == null) {
            throw new IllegalArgumentException("Penghuni pada kontrak tidak boleh null.");
        }
        this.penghuni = penghuni;
    }

    public Kamar getKamar() {
        return kamar;
    }

    public void setKamar(Kamar kamar) {
        if (kamar == null) {
            throw new IllegalArgumentException("Kamar pada kontrak tidak boleh null.");
        }
        this.kamar = kamar;
    }

    public String getTanggalMasuk() {
        return tanggalMasuk;
    }

    public void setTanggalMasuk(String tanggalMasuk) {
        if (tanggalMasuk == null || tanggalMasuk.trim().isEmpty()) {
            throw new IllegalArgumentException("Tanggal masuk tidak boleh kosong.");
        }
        this.tanggalMasuk = tanggalMasuk.trim();
    }

    public boolean isAktif() {
        return aktif;
    }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }
}
