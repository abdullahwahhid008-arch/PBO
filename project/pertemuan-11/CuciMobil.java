class CuciMobilPertemuan11 {
    private String platNomor;
    private LayananCuci11 layanan;

    public CuciMobilPertemuan11(String platNomor, LayananCuci11 layanan) {
        if (platNomor == null || platNomor.isBlank()) {
            throw new IllegalArgumentException("Plat nomor tidak boleh kosong.");
        }
        if (layanan == null) {
            throw new IllegalArgumentException("Layanan cuci wajib ada.");
        }
        this.platNomor = platNomor.trim().toUpperCase();
        this.layanan = layanan;
    }

    public double hitungTotalAkhir() {
        double biaya = layanan.hitungBiaya();
        if (layanan instanceof BisaDiskon11 d) {
            biaya -= d.hitungDiskon(biaya);
        }
        return biaya;
    }

    public void prosesPembayaran(double uangBayar) {
        double tagihan = hitungTotalAkhir();
        if (uangBayar < tagihan) {
            throw new IllegalArgumentException("Uang bayar kurang. Tagihan: Rp" + (long) tagihan);
        }
        System.out.println("=== STRUK TRANSAKSI (PERTEMUAN 11) ===");
        System.out.println("Plat Nomor : " + platNomor);
        System.out.println("Layanan    : " + layanan.getNamaLayanan());
        System.out.println("Tagihan    : Rp" + (long) tagihan);
        System.out.println("Kembalian  : Rp" + (long) (uangBayar - tagihan));
    }
}
