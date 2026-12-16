class CuciReguler08 extends LayananCuci08 implements BisaDiskon08 {
    private boolean pakaiVakum;

    public CuciReguler08(String namaLayanan, double tarifDasar, boolean pakaiVakum) {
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
