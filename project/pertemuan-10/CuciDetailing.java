class CuciDetailing10 extends LayananCuci10 implements BisaDiskon10 {
    private int jumlahTahap;

    public CuciDetailing10(String namaLayanan, double tarifDasar, int jumlahTahap) {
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
