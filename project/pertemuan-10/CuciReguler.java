class CuciReguler10 extends LayananCuci10 implements BisaDiskon10 {
    private boolean pakaiVakum;

    public CuciReguler10(String namaLayanan, double tarifDasar, boolean pakaiVakum) {
        super(namaLayanan, tarifDasar);
        this.pakaiVakum = pakaiVakum;
    }

    @Override
    public double hitungBiaya() {
        return pakaiVakum ? tarifDasar + 15000 : tarifDasar;
    }

    @Override
    public double hitungDiskon(double totalBiaya) {
        return totalBiaya >= 60000 ? totalBiaya * 0.10 : 0;
    }
}
