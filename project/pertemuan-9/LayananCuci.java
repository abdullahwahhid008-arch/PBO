abstract class LayananCuci09 {
    protected String namaLayanan;
    protected double tarifDasar;

    public LayananCuci09(String namaLayanan, double tarifDasar) {
        this.namaLayanan = namaLayanan;
        this.tarifDasar = tarifDasar;
    }

    public abstract double hitungBiaya();

    public String getNamaLayanan() {
        return namaLayanan;
    }
}
