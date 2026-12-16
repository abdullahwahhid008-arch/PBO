class LayananCuci07 {
    protected String namaLayanan;
    protected double tarifDasar;

    public LayananCuci07(String namaLayanan, double tarifDasar) {
        this.namaLayanan = namaLayanan;
        this.tarifDasar = tarifDasar;
    }

    public double hitungBiaya() {
        return tarifDasar;
    }

    public String getDeskripsi() {
        return namaLayanan;
    }
}
