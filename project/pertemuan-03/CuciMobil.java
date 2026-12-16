class CuciMobilPertemuan03 {
    String platNomor;
    String jenisLayanan;
    double harga;

    public void tampilkanData() {
        System.out.println("=== DATA CUCI MOBIL (PERTEMUAN 03) ===");
        System.out.println("Plat Nomor    : " + platNomor);
        System.out.println("Jenis Layanan : " + jenisLayanan);
        System.out.println("Harga         : Rp" + (long) harga);
    }

    public static void main(String[] args) {
        CuciMobilPertemuan03 mobil1 = new CuciMobilPertemuan03();
        mobil1.platNomor = "A 1204 XY";
        mobil1.jenisLayanan = "Cuci Reguler";
        mobil1.harga = 45000;
        mobil1.tampilkanData();
    }
}