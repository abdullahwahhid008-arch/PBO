import java.util.Scanner;

public class SistemPengelolaanLayananCuciMobil {

    static final Scanner input = new Scanner(System.in);

    static void tampilkanMenu() {
        System.out.println("\n=== MENU LAYANAN CUCI MOBIL ===");
        System.out.println("1. Cuci Eksterior            - Rp25.000");
        System.out.println("2. Cuci Eksterior + Interior - Rp40.000");
        System.out.println("3. Cuci Premium              - Rp60.000");
        System.out.println("================================");
    }

    static int tentukanHarga(int pilihan) {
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

    static String tentukanNamaLayanan(int pilihan) {
        switch (pilihan) {
            case 1:
                return "Cuci Eksterior";
            case 2:
                return "Cuci Eksterior + Interior";
            case 3:
                return "Cuci Premium";
            default:
                return "Tidak valid";
        }
    }

    public static void main(String[] args) {
        String ulangi;

        System.out.println("======================================");
        System.out.println(" SISTEM PENGELOLAAN LAYANAN CUCI MOBIL");
        System.out.println("======================================");

        do {
            System.out.print("\nNama pelanggan: ");
            String namaPelanggan = input.nextLine();

            System.out.print("Nomor kendaraan: ");
            String nomorKendaraan = input.nextLine();

            tampilkanMenu();
            System.out.print("Pilih layanan (1-3): ");
            int pilihan = input.nextInt();

            System.out.print("Jumlah kendaraan: ");
            int jumlahKendaraan = input.nextInt();
            input.nextLine();

            int hargaLayanan = tentukanHarga(pilihan);

            if (hargaLayanan > 0 && jumlahKendaraan > 0) {
                int totalBayar = hargaLayanan * jumlahKendaraan;

                System.out.println("\n======= STRUK PEMBAYARAN =======");
                System.out.println("Nama pelanggan  : " + namaPelanggan);
                System.out.println("Nomor kendaraan : " + nomorKendaraan);
                System.out.println("Jenis layanan   : " + tentukanNamaLayanan(pilihan));
                System.out.println("Harga layanan   : Rp" + hargaLayanan);
                System.out.println("Jumlah kendaraan: " + jumlahKendaraan);
                System.out.println("Total pembayaran: Rp" + totalBayar);
                System.out.println("================================");
            } else {
                System.out.println(
                    "Transaksi gagal. Pilihan layanan harus 1-3 "
                    + "dan jumlah kendaraan harus lebih dari 0."
                );
            }

            System.out.print("\nIngin melayani pelanggan berikutnya? (ya/tidak): ");
            ulangi = input.nextLine();
        } while (ulangi.equalsIgnoreCase("ya"));

        System.out.println("\nProgram selesai. Terima kasih.");
        input.close();
    }
}