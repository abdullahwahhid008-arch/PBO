class CuciDetailing07 extends LayananCuci07 {
    private int jumlahTahap;

    public CuciDetailing07(String namaLayanan, double tarifDasar, int jumlahTahap) {
        super(namaLayanan, tarifDasar);
        this.jumlahTahap = jumlahTahap;
    }

    @Override
    public double hitungBiaya() {
        return tarifDasar + (jumlahTahap * 30000);
    }

    @Override
    public String getDeskripsi() {
        return namaLayanan + " (" + jumlahTahap + " tahap)";
    }
}
