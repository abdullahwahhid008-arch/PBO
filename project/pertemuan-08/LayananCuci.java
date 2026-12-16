abstract class LayananCuci08 {
    protected String namaLayanan;
    protected double tarifDasar;

    public LayananCuci08(String namaLayanan, double tarifDasar) {
        this.namaLayanan = namaLayanan;
        this.tarifDasar = tarifDasar;
    }

    public abstract double hitungBiaya();

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public static void main(String[] args) {
        CuciMobilPertemuan08.main(args);
    }
}
                                                