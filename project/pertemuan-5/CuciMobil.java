class CuciMobilPertemuan05 {
    private String platNomor;
    private LayananCuci layanan;

    public CuciMobilPertemuan05(String platNomor, LayananCuci layanan) {
        this.platNomor = platNomor;
        this.layanan = layanan;
    }

    public void cetakTiket() {
        System.out.println("=== TIKET LAYANAN (PERTEMUAN 05) ===");
        System.out.println("Plat Nomor : " + platNomor);
        System.out.println("Paket      : " + layanan.infoPaket());
    }

    public static void main(String[] args) {
        LayananCuci paket = new LayananCuci("Cuci Reguler", 45000);
        CuciMobilPertemuan05 kendaraan = new CuciMobilPertemuan05("A 8821 KL", paket);
        kendaraan.cetakTiket();
    }
}
