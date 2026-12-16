package model;

// [ABSTRACTION] Abstract class dasar untuk seluruh tipe kamar kost
public abstract class Kamar {
    // [ENCAPSULATION] Seluruh atribut bersifat private dan diakses melalui getter/setter
    private String nomorKamar;
    private double hargaDasar;
    private boolean tersedia;

    public Kamar(String nomorKamar, double hargaDasar) {
        setNomorKamar(nomorKamar);
        setHargaDasar(hargaDasar);
        this.tersedia = true;
    }

    public String getNomorKamar() {
        return nomorKamar;
    }

    public void setNomorKamar(String nomorKamar) {
        if (nomorKamar == null || nomorKamar.trim().isEmpty()) {
            throw new IllegalArgumentException("Nomor kamar tidak boleh kosong.");
        }
        this.nomorKamar = nomorKamar.trim();
    }

    public double getHargaDasar() {
        return hargaDasar;
    }

    public void setHargaDasar(double hargaDasar) {
        if (hargaDasar < 0) {
            throw new IllegalArgumentException("Harga dasar kamar tidak boleh negatif.");
        }
        this.hargaDasar = hargaDasar;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    // [ABSTRACTION] Method abstrak yang wajib di-override oleh setiap subclass kamar
    public abstract double hitungBiayaSewa();

    // [ABSTRACTION] Method abstrak untuk menjelaskan fasilitas kamar
    public abstract String getFasilitas();

    // Method konkret untuk menampilkan ringkasan informasi kamar
    public String getInfoSingkat() {
        String status;
        if (tersedia) {
            status = "Tersedia";
        } else {
            status = "Terisi";
        }
        // [POLYMORPHISM - DYNAMIC DISPATCH] Memanggil hitungBiayaSewa() dan getFasilitas() sesuai objek aktual
        return "Kamar " + nomorKamar
                + " | Status: " + status
                + " | Biaya Sewa: Rp" + String.format("%.0f", hitungBiayaSewa())
                + " | Fasilitas: " + getFasilitas();
    }
}
