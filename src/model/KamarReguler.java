package model;

// [INHERITANCE] KamarReguler mewarisi sifat dan perilaku dari abstract class Kamar
public class KamarReguler extends Kamar {
    public KamarReguler(String nomorKamar, double hargaDasar) {
        super(nomorKamar, hargaDasar);
    }

    // [POLYMORPHISM - OVERRIDING] Biaya sewa kamar reguler sama dengan harga dasar
    @Override
    public double hitungBiayaSewa() {
        return getHargaDasar();
    }

    // [POLYMORPHISM - OVERRIDING] Fasilitas standar untuk kamar reguler
    @Override
    public String getFasilitas() {
        return "Kasur, Lemari";
    }
}
