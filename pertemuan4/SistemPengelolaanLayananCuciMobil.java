
import java.util.Scanner;

public class SistemPengelolaanLayananCuciMobil {

    static Scanner input = new Scanner(System.in);

    static void menu() {
        System.out.println("\nMenu Cuci Mobil");
        System.out.println("1. Cuci Eksterior - Rp25000");
        System.out.println("2. Cuci Interior - Rp40000");
        System.out.println("3. Cuci Premium - Rp60000");
    }

    static int harga(int pilih) {
        if (pilih == 1) {
            return 25000;
        } else if (pilih == 2) {
            return 40000;
        } else if (pilih == 3) {
            return 60000;
        } else {
            return 0;
        }
    }

    static int hitung(int harga, int jumlah) {
        return harga * jumlah;
    }

    static void tampilkan(String nama, String plat,
                          int jumlah, int bayar) {
        System.out.println("\nData Pembayaran");
        System.out.println("Nama pelanggan: " + nama);
        System.out.println("Nomor mobil: " + plat);
        System.out.println("Jumlah mobil: " + jumlah);
        System.out.println("Total bayar: Rp" + bayar);
    }

    public static void main(String[] args) {

        System.out.println("Sistem Cuci Mobil");

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan nomor mobil: ");
        String plat = input.nextLine();

        menu();

        System.out.print("Pilih layanan: ");
        int pilih = input.nextInt();

        System.out.print("Jumlah mobil: ");
        int jumlah = input.nextInt();

        int biaya = harga(pilih);

        if (biaya > 0 && jumlah > 0) {
            int bayar = hitung(biaya, jumlah);
            tampilkan(nama, plat, jumlah, bayar);
        } else {
            System.out.println("Pilihan layanan tidak valid.");
        }
    }
}
