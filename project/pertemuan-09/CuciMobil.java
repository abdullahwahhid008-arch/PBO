import java.util.ArrayList;

class CuciMobilPertemuan09 {
    private String platNomor;
    private LayananCuci09 layanan;

    public CuciMobilPertemuan09(String platNomor, LayananCuci09 layanan) {
        this.platNomor = platNomor;
        this.layanan = layanan;
    }

    public double hitungTotalAkhir() {
        double biaya = layanan.hitungBiaya();
        if (layanan instanceof BisaDiskon09 d) {
            biaya -= d.hitungDiskon(biaya);
        }
        return biaya;
    }

    public String ringkasanBaris() {
        return platNomor + " | " + layanan.getNamaLayanan() + " | Total: Rp" + (long) hitungTotalAkhir();
    }

    public static void main(String[] args) {
        ArrayList<CuciMobilPertemuan09> antrean = new ArrayList<>();
        antrean.add(new CuciMobilPertemuan09("A 1001 XY", new CuciReguler09("Cuci Reguler", 45000, true)));
        antrean.add(new CuciMobilPertemuan09("A 2002 YZ", new CuciDetailing09("Detailing", 150000, 1)));

        double omzet = 0;
        System.out.println("=== REKAP ANTREAN CUCI MOBIL (PERTEMUAN 09) ===");
        for (CuciMobilPertemuan09 item : antrean) {
            System.out.println(item.ringkasanBaris());
            omzet += item.hitungTotalAkhir();
        }
        System.out.println("Total Pendapatan: Rp" + (long) omzet);
    }
}
