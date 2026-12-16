class CuciDetailing08 extends LayananCuci08 implements BisaDiskon08 {
    private int jumlahTahap;

    public CuciDetailing08(String namaLayanan, double tarifDasar, int jumlahTahap) {
        super(namaLayanan, tarifDasar);
        this.jumlahTahap = jumlahTahap;
    }

    @Override
    public double hitungBiaya() {
        return tarifDasar + (jumlahTahap * 30000);
    }

    @Override
    public double hitungDiskon(double totalBiaya) {
        return totalBiaya * 0.15;
    }
}
