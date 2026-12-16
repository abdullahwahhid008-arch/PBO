class CuciReguler11 extends LayananCuci11 implements BisaDiskon11 {
    private boolean pakaiVakum;

    public CuciReguler11(String namaLayanan, double tarifDasar, boolean pakaiVakum) {
        super(namaLayanan, tarifDasar);
        this.pakaiVakum = pakaiVakum;
    }

    @Override
    public double hitungBiaya() {
        return pakaiVakum ? tarifDasar + 15000 : tarifDasar;
    }

    @Override
    public double hitungDiskon(double totalBiaya) throws IllegalArgumentException {
        if (totalBiaya < 0) {
            throw new IllegalArgumentException("Total biaya tidak boleh negatif.");
        }
        return totalBiaya >= 60000 ? totalBiaya * 0.10 : 0;
    }
}
