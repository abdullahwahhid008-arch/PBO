abstract class LayananCuci11 {
    protected String namaLayanan;
    protected double tarifDasar;

    public LayananCuci11(String namaLayanan, double tarifDasar) throws IllegalArgumentException {
        if (namaLayanan == null || namaLayanan.isBlank()) {
            throw new IllegalArgumentException("Nama layanan tidak boleh kosong.");
        }
        if (tarifDasar <= 0) {
            throw new IllegalArgumentException("Tarif dasar harus lebih dari 0.");
        }
        this.namaLayanan = namaLayanan;
        this.tarifDasar = tarifDasar;
    }

    public abstract double hitungBiaya();

    public String getNamaLayanan() {
        return namaLayanan;
    }
}
