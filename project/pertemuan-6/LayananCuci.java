class LayananCuci06 {
    protected String namaLayanan;
    protected double tarifDasar;

    public LayananCuci06(String namaLayanan, double tarifDasar) {
        this.namaLayanan = namaLayanan;
        this.tarifDasar = tarifDasar;
    }

    public double hitungBiaya() {
        return tarifDasar;
    }

    public String getRingkasan() {
        return namaLayanan + " -> Rp" + (long) hitungBiaya();
    }
}
