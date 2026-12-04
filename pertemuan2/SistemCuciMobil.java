import java.util.Scanner;

public class SistemCuciMobil {

    static Scanner input = new Scanner(System.in);

    // Method untuk menampilkan menu layanan
    static void tampilkanMenu() {
        System.out.println("\n=== MENU LAYANAN CUCI MOBIL ===");
        System.out.println("1. Cuci Eksterior            - Rp25.000");
        System.out.println("2. Cuci Eksterior + Interior - Rp40.000");
        System.out.println("3. Cuci Premium              - Rp60.000");
        System.out.println("================================");
    }

    // Method untuk menentukan harga layanan
    static double tentukanHarga(int pilihan) {
        switch (pilihan) {
            case 1:
                return 25000;
            case 2:
                return 40000;
            case 3:
                return 60000;
            default:
                return 0;
        }
    }

    // Method untuk menentukan nama layanan
    static String tentukanNamaLayanan(int pilihan) {
        switch (pilihan) {
            case 1:
                return "Cuci Eksterior";
            case 2:
                return "Cuci Eksterior + Interior";
            case 3:
                return "Cuci Premium";
            default:
                return "Tidak Valid";
        }
    }

    // Method untuk menghitung total pembayaran
    static double hitungTotal(double harga, int jumlah) {
        return harga * jumlah;
    }

    // Method utama program
    public static void main(String[] args) {

        String namaPelanggan;
        String nomorKendaraan;
        String namaLayanan;

        int pilihan;
        int jumlahKendaraan;

        double hargaLayanan;
        double totalBayar;

        boolean transaksiValid;

        System.out.println("==================================");
        System.out.println(" SISTEM PENGELOLAAN CUCI MOBIL");
        System.out.println("==================================");

        System.out.print("Nama pelanggan: ");
        namaPelanggan = input.nextLine();

        System.out.print("Nomor kendaraan: ");
        nomorKendaraan = input.nextLine();

        tampilkanMenu();

        System.out.print("Pilih layanan (1-3): ");
        pilihan = input.nextInt();

        System.out.print("Jumlah kendaraan: ");
        jumlahKendaraan = input.nextInt();

        hargaLayanan = tentukanHarga(pilihan);
        namaLayanan = tentukanNamaLayanan(pilihan);

        transaksiValid =
                hargaLayanan > 0 && jumlahKendaraan > 0;

        if (transaksiValid) {

            totalBayar = hitungTotal(
                    hargaLayanan, jumlahKendaraan);

            System.out.println("\n======= STRUK PEMBAYARAN =======");
            System.out.println("Nama pelanggan  : " + namaPelanggan);
            System.out.println("Nomor kendaraan : " + nomorKendaraan);
            System.out.println("Jenis layanan   : " + namaLayanan);
            System.out.printf("Harga layanan   : Rp%.0f%n", hargaLayanan);
            System.out.println("Jumlah kendaraan: " + jumlahKendaraan);
            System.out.printf("Total pembayaran: Rp%.0f%n", totalBayar);
            System.out.println("================================");
            System.out.println("Terima kasih telah menggunakan layanan kami.");

        } else {
            System.out.println(
                "Transaksi gagal! Periksa pilihan layanan "
                + "dan jumlah kendaraan."
            );
        }

        input.close();
    }
}
