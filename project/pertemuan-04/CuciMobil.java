class CuciMobilPertemuan04 {
    private String platNomor;
    private String jenisLayanan;
    private double harga;

    public CuciMobilPertemuan04(String platNomor, String jenisLayanan, double harga) {
        this.platNomor = platNomor;
        this.jenisLayanan = jenisLayanan;
        this.harga = harga;
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public void setPlatNomor(String platNomor) {
        this.platNomor = platNomor;
    }

    public String getJenisLayanan() {
        return jenisLayanan;
    }

    public void setJenisLayanan(String jenisLayanan) {
        this.jenisLayanan = jenisLayanan;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        if (harga >= 0) {
            this.harga = harga;
        }
    }

    public void tampilkanInfo() {
        System.out.println("=== DATA CUCI MOBIL (PERTEMUAN 04) ===");
        System.out.println("Plat Nomor    : " + platNomor);
        System.out.println("Jenis Layanan : " + jenisLayanan);
        System.out.println("Harga         : Rp" + (long) harga);
    }

    public static void main(String[] args) {
        CuciMobilPertemuan04 unit = new CuciMobilPertemuan04("A 4582 ZB", "Cuci + Wax", 75000);
        unit.tampilkanInfo();
    }
}
