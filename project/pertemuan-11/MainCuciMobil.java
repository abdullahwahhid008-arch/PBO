import java.util.InputMismatchException;
import java.util.Scanner;

public class MainCuciMobil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("=== SISTEM PENGELOLAAN LAYANAN CUCI MOBIL (PERTEMUAN 11) ===");
                System.out.println("1. Cuci Reguler");
                System.out.println("2. Cuci Detailing");
                System.out.println("0. Keluar");
                System.out.print("Pilih menu: ");
                int menu = sc.nextInt();
                sc.nextLine();

                if (menu == 0) {
                    System.out.println("Program selesai.");
                    break;
                }

                System.out.print("Plat Nomor: ");
                String plat = sc.nextLine();

                LayananCuci11 layanan;
                if (menu == 1) {
                    System.out.print("Pakai vakum (true/false): ");
                    boolean vakum = sc.nextBoolean();
                    sc.nextLine();
                    layanan = new CuciReguler11("Cuci Reguler", 45000, vakum);
                } else if (menu == 2) {
                    System.out.print("Jumlah tahap detailing: ");
                    int tahap = sc.nextInt();
                    sc.nextLine();
                    layanan = new CuciDetailing11("Cuci Detailing", 150000, tahap);
                } else {
                    throw new IllegalArgumentException("Menu tidak valid.");
                }

                CuciMobilPertemuan11 unit = new CuciMobilPertemuan11(plat, layanan);
                System.out.println("Total tagihan: Rp" + (long) unit.hitungTotalAkhir());

                System.out.print("Masukkan uang bayar: ");
                double bayar = sc.nextDouble();
                sc.nextLine();

                unit.prosesPembayaran(bayar);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Error: Masukkan angka/boolean sesuai format.");
                sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("--- Proses percobaan selesai ---");
            }
        }

        sc.close();
    }
}
