class CuciDetailing06 extends LayananCuci06 {
    private int jumlahTahap;

    public CuciDetailing06(String namaLayanan, double tarifDasar, int jumlahTahap) {
        super(namaLayanan, tarifDasar);
        this.jumlahTahap = jumlahTahap;
    }

    @Override
    public double hitungBiaya() {
        return tarifDasar + (jumlahTahap * 30000);
    }
}
