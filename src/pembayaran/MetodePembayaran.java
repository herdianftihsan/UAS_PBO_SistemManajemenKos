package pembayaran;

// [ABSTRACTION & STRATEGY PATTERN] Interface kontrak strategi metode pembayaran
public interface MetodePembayaran {
    boolean prosesBayar(double totalBayar);

    String getNamaMetode();
}
