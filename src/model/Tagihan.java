package model;

import java.util.ArrayList;

public class Tagihan {
    // [ENCAPSULATION] Seluruh atribut bersifat private
    private String idTagihan;
    // [ASSOCIATION] Tagihan merujuk pada KontrakSewa
    private KontrakSewa kontrak;
    private String bulan;
    // [COMPOSITION] Daftar DetailBiaya dimiliki penuh oleh Tagihan (siklus hidup terikat pada Tagihan)
    private ArrayList<DetailBiaya> daftarDetailBiaya;
    private boolean lunas;

    public Tagihan(String idTagihan, KontrakSewa kontrak, String bulan) {
        setIdTagihan(idTagihan);
        setKontrak(kontrak);
        setBulan(bulan);
        this.daftarDetailBiaya = new ArrayList<DetailBiaya>();
        this.lunas = false;
    }

    public String getIdTagihan() {
        return idTagihan;
    }

    public void setIdTagihan(String idTagihan) {
        if (idTagihan == null || idTagihan.trim().isEmpty()) {
            throw new IllegalArgumentException("ID tagihan tidak boleh kosong.");
        }
        this.idTagihan = idTagihan.trim();
    }

    public KontrakSewa getKontrak() {
        return kontrak;
    }

    public void setKontrak(KontrakSewa kontrak) {
        if (kontrak == null) {
            throw new IllegalArgumentException("Kontrak sewa tidak boleh null.");
        }
        this.kontrak = kontrak;
    }

    public String getBulan() {
        return bulan;
    }

    public void setBulan(String bulan) {
        if (bulan == null || bulan.trim().isEmpty()) {
            throw new IllegalArgumentException("Bulan tagihan tidak boleh kosong.");
        }
        this.bulan = bulan.trim();
    }

    public boolean isLunas() {
        return lunas;
    }

    public void setLunas(boolean lunas) {
        this.lunas = lunas;
    }

    public ArrayList<DetailBiaya> getDaftarDetailBiaya() {
        return new ArrayList<DetailBiaya>(daftarDetailBiaya);
    }

    public void tambahBiaya(String namaKomponen, double nominal) {
        // [COMPOSITION] Objek DetailBiaya diinstansiasi langsung di dalam class Tagihan
        DetailBiaya biayaBaru = new DetailBiaya(namaKomponen, nominal);
        daftarDetailBiaya.add(biayaBaru);
    }

    public double hitungTotalTagihan() {
        // [POLYMORPHISM - DYNAMIC DISPATCH] hitungBiayaSewa() dipanggil sesuai tipe kamar aktual (Reguler/VIP)
        double total = kontrak.getKamar().hitungBiayaSewa();
        for (DetailBiaya detail : daftarDetailBiaya) {
            total = total + detail.getNominal();
        }
        return total;
    }
}
