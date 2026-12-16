package pembayaran;

// [POLYMORPHISM & STRATEGY PATTERN] Implementasi pembayaran tunai
public class BayarTunai implements MetodePembayaran {
    // [ENCAPSULATION] Atribut nominal uang tunai bersifat private
    private double uangDiberikan;

    public BayarTunai(double uangDiberikan) {
        setUangDiberikan(uangDiberikan);
    }

    public double getUangDiberikan() {
        return uangDiberikan;
    }

    public void setUangDiberikan(double uangDiberikan) {
        if (uangDiberikan < 0) {
            throw new IllegalArgumentException("Uang yang diberikan tidak boleh negatif.");
        }
        this.uangDiberikan = uangDiberikan;
    }

    @Override
    public boolean prosesBayar(double totalBayar) {
        if (totalBayar < 0) {
            System.out.println("Total bayar tidak valid.");
            return false;
        }
        if (uangDiberikan < totalBayar) {
            double kekurangan = totalBayar - uangDiberikan;
            System.out.println("Pembayaran Tunai GAGAL: uang kurang Rp" + String.format("%.0f", kekurangan));
            return false;
        }

        double kembalian = uangDiberikan - totalBayar;
        System.out.println("--- Pembayaran Tunai Berhasil ---");
        System.out.println("Total Tagihan : Rp" + String.format("%.0f", totalBayar));
        System.out.println("Uang Diberikan: Rp" + String.format("%.0f", uangDiberikan));
        System.out.println("Kembalian     : Rp" + String.format("%.0f", kembalian));
        return true;
    }

    @Override
    public String getNamaMetode() {
        return "Tunai";
    }
}
