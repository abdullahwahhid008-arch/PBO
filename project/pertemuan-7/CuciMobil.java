public class CuciMobil {
    public static void cetakDaftar(LayananCuci07[] daftarLayanan) {
        System.out.println("=== DAFTAR LAYANAN POLIMORFIK (PERTEMUAN 07) ===");
        for (LayananCuci07 item : daftarLayanan) {
            System.out.println("- " + item.getDeskripsi() + " : Rp" + (long) item.hitungBiaya());
        }
    }

    public static void main(String[] args) {
        LayananCuci07[] antreanLayanan = {
            new CuciReguler07("Cuci Reguler", 45000, false),
            new CuciReguler07("Cuci Reguler", 45000, true),
            new CuciDetailing07("Detailing Interior & Eksterior", 160000, 2)
        };
        cetakDaftar(antreanLayanan);
    }
}
