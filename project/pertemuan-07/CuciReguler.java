class CuciReguler07 extends LayananCuci07 {
    private boolean pakaiVakum;

    public CuciReguler07(String namaLayanan, double tarifDasar, boolean pakaiVakum) {
        super(namaLayanan, tarifDasar);
        this.pakaiVakum = pakaiVakum;
    }

    @Override
    public double hitungBiaya() {
        return pakaiVakum ? tarifDasar + 15000 : tarifDasar;
    }

    @Override
    public String getDeskripsi() {
        return namaLayanan + (pakaiVakum ? " + Vakum" : "");
    }
}
