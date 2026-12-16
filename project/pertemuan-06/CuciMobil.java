class CuciMobilPertemuan06 {
    private String platNomor;
    private LayananCuci06 layanan;

    public CuciMobilPertemuan06(String platNomor, LayananCuci06 layanan) {
        this.platNomor = platNomor;
        this.layanan = layanan;
    }

    public void tampilkanTagihan() {
        System.out.println("Mobil [" + platNomor + "] | " + layanan.getRingkasan());
    }

    public static void main(String[] args) {
        CuciMobilPertemuan06 m1 = new CuciMobilPertemuan06("A 1111 AA", new CuciReguler06("Cuci Reguler", 45000, true));
        CuciMobilPertemuan06 m2 = new CuciMobilPertemuan06("A 2222 BB", new CuciDetailing06("Salon Mobil", 150000, 2));
        m1.tampilkanTagihan();
        m2.tampilkanTagihan();
    }
}
