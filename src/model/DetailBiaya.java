package model;

public class DetailBiaya {
    // [ENCAPSULATION] Atribut komponen biaya bersifat private dengan validasi
    private String namaKomponen;
    private double nominal;

    public DetailBiaya(String namaKomponen, double nominal) {
        setNamaKomponen(namaKomponen);
        setNominal(nominal);
    }

    public String getNamaKomponen() {
        return namaKomponen;
    }

    public void setNamaKomponen(String namaKomponen) {
        if (namaKomponen == null || namaKomponen.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama komponen biaya tidak boleh kosong.");
        }
        this.namaKomponen = namaKomponen.trim();
    }

    public double getNominal() {
        return nominal;
    }

    public void setNominal(double nominal) {
        if (nominal < 0) {
            throw new IllegalArgumentException("Nominal biaya tidak boleh negatif.");
        }
        this.nominal = nominal;
    }
}
