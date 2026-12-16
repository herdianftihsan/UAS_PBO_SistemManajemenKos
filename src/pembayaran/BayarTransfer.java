package pembayaran;

// [POLYMORPHISM & STRATEGY PATTERN] Implementasi pembayaran via transfer bank
public class BayarTransfer implements MetodePembayaran {
    // [ENCAPSULATION] Atribut bank dan nomor rekening bersifat private
    private String namaBank;
    private String nomorRekening;

    public BayarTransfer(String namaBank, String nomorRekening) {
        setNamaBank(namaBank);
        setNomorRekening(nomorRekening);
    }

    public String getNamaBank() {
        return namaBank;
    }

    public void setNamaBank(String namaBank) {
        if (namaBank == null || namaBank.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama bank tidak boleh kosong.");
        }
        this.namaBank = namaBank.trim();
    }

    public String getNomorRekening() {
        return nomorRekening;
    }

    public void setNomorRekening(String nomorRekening) {
        if (nomorRekening == null || nomorRekening.trim().isEmpty()) {
            throw new IllegalArgumentException("Nomor rekening tidak boleh kosong.");
        }
        this.nomorRekening = nomorRekening.trim();
    }

    @Override
    public boolean prosesBayar(double totalBayar) {
        if (totalBayar < 0) {
            System.out.println("Total bayar tidak valid.");
            return false;
        }
        System.out.println("--- Pembayaran Transfer Berhasil ---");
        System.out.println("Bank Tujuan   : " + namaBank);
        System.out.println("No. Rekening  : " + nomorRekening);
        System.out.println("Nominal Masuk : Rp" + String.format("%.0f", totalBayar));
        return true;
    }

    @Override
    public String getNamaMetode() {
        return "Transfer Bank (" + namaBank + ")";
    }
}
