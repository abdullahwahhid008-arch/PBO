class CuciMobilPertemuan08 {
    private String platNomor;
    private LayananCuci08 layanan;

    public CuciMobilPertemuan08(String platNomor, LayananCuci08 layanan) {
        this.platNomor = platNomor;
        this.layanan = layanan;
    }

    public void cetakStruk() {
        double biayaAwal = layanan.hitungBiaya();
        double diskon = 0;
        if (layanan instanceof BisaDiskon08 promo) {
            diskon = promo.hitungDiskon(biayaAwal);
        }
        double totalBayar = biayaAwal - diskon;

        System.out.println("=== STRUK (PERTEMUAN 08) ===");
        System.out.println("Plat Nomor : " + platNomor);
        System.out.println("Layanan    : " + layanan.getNamaLayanan());
        System.out.println("Biaya Awal : Rp" + (long) biayaAwal);
        System.out.println("Diskon     : Rp" + (long) diskon);
        System.out.println("Total Bayar: Rp" + (long) totalBayar);
    }

    public static void main(String[] args) {
        CuciMobilPertemuan08 unit = new CuciMobilPertemuan08("A 3091 CD", new CuciDetailing08("Full Detailing", 150000, 2));
        unit.cetakStruk();
    }
}
