package model;

// [INHERITANCE] KamarVIP mewarisi class Kamar dan menambahkan fasilitas serta biaya tambahan
public class KamarVIP extends Kamar {
    // [ENCAPSULATION] Atribut private khusus KamarVIP
    private double biayaFasilitasTambahan;

    public KamarVIP(String nomorKamar, double hargaDasar, double biayaFasilitasTambahan) {
        super(nomorKamar, hargaDasar);
        setBiayaFasilitasTambahan(biayaFasilitasTambahan);
    }

    public double getBiayaFasilitasTambahan() {
        return biayaFasilitasTambahan;
    }

    public void setBiayaFasilitasTambahan(double biayaFasilitasTambahan) {
        if (biayaFasilitasTambahan < 0) {
            throw new IllegalArgumentException("Biaya fasilitas tambahan tidak boleh negatif.");
        }
        this.biayaFasilitasTambahan = biayaFasilitasTambahan;
    }

    // [POLYMORPHISM - OVERRIDING] Biaya sewa VIP = harga dasar + biaya fasilitas tambahan
    @Override
    public double hitungBiayaSewa() {
        return getHargaDasar() + biayaFasilitasTambahan;
    }

    // [POLYMORPHISM - OVERRIDING] Fasilitas lengkap untuk kamar VIP
    @Override
    public String getFasilitas() {
        return "Kasur, Lemari, AC, Wi-Fi, Kamar Mandi Dalam";
    }
}
