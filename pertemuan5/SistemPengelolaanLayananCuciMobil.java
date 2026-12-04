
import java.util.Scanner;

class TransaksiCuciMobil {
    private String namaPelanggan;
    private String nomorKendaraan;
    private int pilihanLayanan;
    private int jumlahKendaraan;

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public void setNamaPelanggan(String namaPelanggan) {
        if (namaPelanggan == null || namaPelanggan.isBlank()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong.");
        }
        this.namaPelanggan = namaPelanggan;
    }

    public String getNomorKendaraan() {
        return nomorKendaraan;
    }

    public void setNomorKendaraan(String nomorKendaraan) {
        if (nomorKendaraan == null || nomorKendaraan.isBlank()) {
            throw new IllegalArgumentException("Nomor kendaraan tidak boleh kosong.");
        }
        this.nomorKendaraan = nomorKendaraan;
    }

    public int getPilihanLayanan() {
        return pilihanLayanan;
    }

    public void setPilihanLayanan(int pilihanLayanan) {
        if (pilihanLayanan < 1 || pilihanLayanan > 3) {
            throw new IllegalArgumentException("Pilih layanan 1 sampai 3.");
        }
        this.pilihanLayanan = pilihanLayanan;
    }

    public int getJumlahKendaraan() {
        return jumlahKendaraan;
    }

    public void setJumlahKendaraan(int jumlahKendaraan) {
        if (jumlahKendaraan <= 0) {
            throw new IllegalArgumentException("Jumlah kendaraan harus lebih dari 0.");
        }
        this.jumlahKendaraan = jumlahKendaraan;
    }

    public String getNamaLayanan() {
        switch (pilihanLayanan) {
            case 1:
                return "Cuci Eksterior";
            case 2:
                return "Cuci Eksterior + Interior";
            case 3:
                return "Cuci Premium";
            default:
                throw new IllegalStateException("Layanan belum dipilih.");
        }
    }

    public int getHargaLayanan() {
        switch (pilihanLayanan) {
            case 1:
                return 25000;
            case 2:
                return 40000;
            case 3:
                return 60000;
            default:
                throw new IllegalStateException("Layanan belum dipilih.");
        }
    }

    public int hitungTotal() {
        return getHargaLayanan() * jumlahKendaraan;
    }

    public void cetakStruk() {
        System.out.println("\n======= STRUK PEMBAYARAN =======");
        System.out.println("Nama pelanggan  : " + getNamaPelanggan());
        System.out.println("Nomor kendaraan : " + getNomorKendaraan());
        System.out.println("Jenis layanan   : " + getNamaLayanan());
        System.out.println("Harga layanan   : Rp" + getHargaLayanan());
        System.out.println("Jumlah kendaraan: " + getJumlahKendaraan());
        System.out.println("Total pembayaran: Rp" + hitungTotal());
        System.out.println("================================");
    }
}

public class SistemPengelolaanLayananCuciMobil {
    static Scanner input = new Scanner(System.in);

    static void tampilkanMenu() {
        System.out.println("\n=== MENU LAYANAN CUCI MOBIL ===");
        System.out.println("1. Cuci Eksterior            - Rp25.000");
        System.out.println("2. Cuci Eksterior + Interior - Rp40.000");
        System.out.println("3. Cuci Premium              - Rp60.000");
        System.out.println("================================");
    }

    public static void main(String[] args) {
        String ulangi;

        do {
            TransaksiCuciMobil transaksi = new TransaksiCuciMobil();

            System.out.print("\nNama pelanggan: ");
            String nama = input.nextLine();

            System.out.print("Nomor kendaraan: ");
            String nomor = input.nextLine();

            tampilkanMenu();

            System.out.print("Pilih layanan (1-3): ");
            int pilihan = input.nextInt();

            System.out.print("Jumlah kendaraan: ");
            int jumlah = input.nextInt();
            input.nextLine();

            try {
                transaksi.setNamaPelanggan(nama);
                transaksi.setNomorKendaraan(nomor);
                transaksi.setPilihanLayanan(pilihan);
                transaksi.setJumlahKendaraan(jumlah);

                transaksi.cetakStruk();
            } catch (IllegalArgumentException e) {
                System.out.println("Transaksi gagal: " + e.getMessage());
            }

            System.out.print("\nMelayani pelanggan berikutnya? (ya/tidak): ");
            ulangi = input.nextLine();

        } while (ulangi.equalsIgnoreCase("ya"));

        System.out.println("Program selesai. Terima kasih.");
        input.close();
    }
}
