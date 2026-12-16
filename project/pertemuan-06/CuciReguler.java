class CuciReguler06 extends LayananCuci06 {
    private boolean pakaiVakum;

    public CuciReguler06(String namaLayanan, double tarifDasar, boolean pakaiVakum) {
        super(namaLayanan, tarifDasar);
        this.pakaiVakum = pakaiVakum;
    }

    @Override
    public double hitungBiaya() {
        return pakaiVakum ? tarifDasar + 15000 : tarifDasar;
    }

    public static void main(String[] args) {
        CuciMobilPertemuan06.main(args);
    }
}
