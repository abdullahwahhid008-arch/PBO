package pertemuan_10.kuis;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Mengubah huruf pertama menjadi kapital
    public static String hurufKapital(String teks) {
        if (teks == null || teks.isEmpty()) {
            return teks;
        }

        return teks.substring(0, 1).toUpperCase()
                + teks.substring(1).toLowerCase();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Hewan> dataHewan = new ArrayList<>();

        System.out.println("==================================");
        System.out.println("   APLIKASI PERTAHANAN DIRI HEWAN");
        System.out.println("==================================");

        // Input dua data hewan
        for (int i = 1; i <= 2; i++) {

            System.out.println();

            System.out.print("Nama Hewan : ");
            String nama = hurufKapital(scanner.nextLine());

            System.out.print("Umur       : ");
            int umur = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Habitat    : ");
            String habitat = hurufKapital(scanner.nextLine());

            System.out.println();
            System.out.println("Pilih Cara Pertahanan:");
            System.out.println("1. Menggunakan Duri");
            System.out.println("2. Menggunakan Tempurung");

            System.out.print("Pilihan Anda: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    dataHewan.add(
                        new Menggunakan_Duri(nama, umur, habitat)
                    );
                    break;

                case 2:
                    dataHewan.add(
                        new Menggunakan_Tempurung(nama, umur, habitat)
                    );
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
                    i--;
                    continue;
            }
        }

        // Menampilkan hasil seluruh data
        System.out.println();
        System.out.println("==================================");
        System.out.println("       DAFTAR HEWAN");
        System.out.println("==================================");

        for (Hewan hewan : dataHewan) {

            System.out.println();

            hewan.tampilkanIdentitas();
            hewan.caraMelindungiDiri();
        }

        scanner.close();
    }
}
