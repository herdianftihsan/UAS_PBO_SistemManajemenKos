package model;

public class Penghuni {
    // [ENCAPSULATION] Seluruh atribut penghuni bersifat private
    private String idPenghuni;
    private String nama;
    private String noHp;

    public Penghuni(String idPenghuni, String nama, String noHp) {
        setIdPenghuni(idPenghuni);
        setNama(nama);
        setNoHp(noHp);
    }

    public String getIdPenghuni() {
        return idPenghuni;
    }

    public void setIdPenghuni(String idPenghuni) {
        if (idPenghuni == null || idPenghuni.trim().isEmpty()) {
            throw new IllegalArgumentException("ID penghuni tidak boleh kosong.");
        }
        this.idPenghuni = idPenghuni.trim();
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama penghuni tidak boleh kosong.");
        }
        this.nama = nama.trim();
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        if (noHp == null || noHp.trim().isEmpty()) {
            throw new IllegalArgumentException("Nomor HP tidak boleh kosong.");
        }
        this.noHp = noHp.trim();
    }
}
