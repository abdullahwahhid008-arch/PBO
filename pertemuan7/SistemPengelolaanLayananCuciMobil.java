import java.util.Scanner;

interface Transaksi {
    String getNamaPelanggan();
    void setNamaPelanggan(String namaPelanggan);
    String getNomorKendaraan();
    void setNomorKendaraan(String nomorKendaraan);
    int getJumlahKendaraan();
    void setJumlahKendaraan(int jumlahKendaraan);
    String getStatus();
}

interface DapatDiselesaikan {
    void selesaikanTransaksi();
}

class TransaksiCuciMobil implements Transaksi, DapatDiselesaikan {
    private String namaPelanggan;
    private String nomorKendaraan;
    private int jumlahKendaraan;
    private int pilihanLayanan;
    private String status;

    public TransaksiCuciMobil() {
        namaPelanggan = "";
        nomorKendaraan = "";
        jumlahKendaraan = 0;
        pilihanLayanan = 0;
        status = "Belum selesai";
    }

    @Override
    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    @Override
    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    @Override
    public String getNomorKendaraan() {
        return nomorKendaraan;
    }

    @Override
    public void setNomorKendaraan(String nomorKendaraan) {
        this.nomorKendaraan = nomorKendaraan;
    }

    @Override
    public int getJumlahKendaraan() {
        return jumlahKendaraan;
    }

    @Override
    public void setJumlahKendaraan(int jumlahKendaraan) {
        this.jumlahKendaraan = jumlahKendaraan;
    }

    @Override
    public String getStatus() {
        return status;
    }

    @Override
    public void selesaikanTransaksi() {
        status = "Selesai";
    }

    public int getPilihanLayanan() {
        return pilihanLayanan;
    }

    public void setPilihanLayanan(int pilihanLayanan) {
        this.pilihanLayanan = pilihanLayanan;
    }

    public String getNamaLayanan() {
        if (pilihanLayanan == 1) {
            return "Cuci Eksterior";
        } else if (pilihanLayanan == 2) {
            return "Cuci Eksterior dan Interior";
        } else {
            return "Cuci Premium";
        }
    }

    public int getHargaLayanan() {
        if (pilihanLayanan == 1) {
            return 25000;
        } else if (pilihanLayanan == 2) {
            return 40000;
        } else {
            return 60000;
        }
    }

    public int hitungTotal() {
        return getHargaLayanan() * getJumlahKendaraan();
    }

    public void cetakStruk() {
        System.out.println("\n--- Struk Cuci Mobil ---");
        System.out.println("Nama pelanggan  : " + getNamaPelanggan());
        System.out.println("Nomor kendaraan : " + getNomorKendaraan());
        System.out.println("Layanan         : " + getNamaLayanan());
        System.out.println("Harga           : Rp" + getHargaLayanan());
        System.out.println("Jumlah kendaraan: " + getJumlahKendaraan());
        System.out.println("Total           : Rp" + hitungTotal());
        System.out.println("Status          : " + getStatus());
    }
}

public class SistemPengelolaanLayananCuciMobil {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TransaksiCuciMobil transaksi = new TransaksiCuciMobil();

        System.out.println("=== Layanan Cuci Mobil ===");
        System.out.println("1. Cuci Eksterior - Rp25000");
        System.out.println("2. Cuci Eksterior dan Interior - Rp40000");
        System.out.println("3. Cuci Premium - Rp60000");

        System.out.print("Nama pelanggan: ");
        transaksi.setNamaPelanggan(input.nextLine());

        System.out.print("Nomor kendaraan: ");
        transaksi.setNomorKendaraan(input.nextLine());

        System.out.print("Pilih layanan (1-3): ");
        int layanan = input.nextInt();

        System.out.print("Jumlah kendaraan: ");
        int jumlah = input.nextInt();

        if (layanan >= 1 && layanan <= 3 && jumlah > 0) {
            transaksi.setPilihanLayanan(layanan);
            transaksi.setJumlahKendaraan(jumlah);
            transaksi.selesaikanTransaksi();
            transaksi.cetakStruk();
        } else {
            System.out.println("Pilihan layanan atau jumlah kendaraan salah.");
        }

        input.close();
    }
}
