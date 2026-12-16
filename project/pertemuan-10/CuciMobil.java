import java.util.Scanner;

class CuciMobilPertemuan10 {
    private String platNomor;
    private LayananCuci10 layanan;

    public CuciMobilPertemuan10(String platNomor, LayananCuci10 layanan) {
        this.platNomor = platNomor;
        this.layanan = layanan;
    }

    public double hitungTotalAkhir() {
        double biaya = layanan.hitungBiaya();
        if (layanan instanceof BisaDiskon10 d) {
            biaya -= d.hitungDiskon(biaya);
        }
        return biaya;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== INPUT LAYANAN CUCI MOBIL (PERTEMUAN 10) ===");
        System.out.print("Plat Nomor: ");
        String plat = sc.nextLine();

        System.out.println("1. Cuci Reguler | 2. Cuci Detailing");
        System.out.print("Pilih jenis: ");
        int pilih = sc.nextInt();
        sc.nextLine();

        LayananCuci10 layanan;
        if (pilih == 2) {
            System.out.print("Jumlah tahap detailing: ");
            int tahap = sc.nextInt();
            layanan = new CuciDetailing10("Cuci Detailing", 150000, tahap);
        } else {
            System.out.print("Pakai vakum (true/false): ");
            boolean vakum = sc.nextBoolean();
            layanan = new CuciReguler10("Cuci Reguler", 45000, vakum);
        }

        CuciMobilPertemuan10 unit = new CuciMobilPertemuan10(plat, layanan);
        System.out.println("Plat: " + unit.platNomor + " | Layanan: " + layanan.getNamaLayanan());
        System.out.println("Total Bayar: Rp" + (long) unit.hitungTotalAkhir());

        sc.close();
    }
}
