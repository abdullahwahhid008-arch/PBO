
import java.util.Scanner;

class TransaksiCuciMobil {
    private String nama;
    private String nomorPolisi;
    private int layanan;
    private int jumlah;

    // CONST (Constructor)
    public TransaksiCuciMobil() {
        nama = "";
        nomorPolisi = "";
        layanan = 0;
        jumlah = 0;
    }

    // GET dan SET nama pelanggan
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // GET dan SET nomor polisi
    public String getNomorPolisi() {
        return nomorPolisi;
    }

    public void setNomorPolisi(String nomorPolisi) {
        this.nomorPolisi = nomorPolisi;
    }

    // GET dan SET pilihan layanan
    public int getLayanan() {
        return layanan;
    }

    public void setLayanan(int layanan) {
        if (layanan >= 1 && layanan <= 3) {
            this.layanan = layanan;
        }
    }

    // GET dan SET jumlah kendaraan
    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        if (jumlah > 0) {
            this.jumlah = jumlah;
        }
    }

    // Menentukan nama layanan
    public String namaLayanan() {
        if (layanan == 1) {
            return "Cuci Eksterior";
        } else if (layanan == 2) {
            return "Cuci Eksterior dan Interior";
        } else if (layanan == 3) {
            return "Cuci Premium";
        } else {
            return "Belum memilih layanan";
        }
    }

    // Menentukan harga layanan
    public int hargaLayanan() {
        if (layanan == 1) {
            return 25000;
        } else if (layanan == 2) {
            return 40000;
        } else if (layanan == 3) {
            return 60000;
        } else {
            return 0;
        }
    }

    // Menghitung total pembayaran
    public int hitungTotal() {
        return hargaLayanan() * jumlah;
    }

    // Menampilkan struk
    public void cetakStruk() {
        System.out.println("\n=== STRUK CUCI MOBIL ===");
        System.out.println("Nama pelanggan : " + getNama());
        System.out.println("Nomor polisi   : " + getNomorPolisi());
        System.out.println("Layanan        : " + namaLayanan());
        System.out.println("Harga          : Rp" + hargaLayanan());
        System.out.println("Jumlah mobil   : " + getJumlah());
        System.out.println("Total bayar    : Rp" + hitungTotal());
        System.out.println("========================");
    }
}

public class SistemPengelolaanLayananCuciMobil {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TransaksiCuciMobil data = new TransaksiCuciMobil();

        System.out.println("SISTEM PENGELOLAAN LAYANAN CUCI MOBIL");
        System.out.println("1. Cuci Eksterior - Rp25000");
        System.out.println("2. Cuci Eksterior dan Interior - Rp40000");
        System.out.println("3. Cuci Premium - Rp60000");

        System.out.print("Masukkan nama pelanggan: ");
        data.setNama(input.nextLine());

        System.out.print("Masukkan nomor polisi: ");
        data.setNomorPolisi(input.nextLine());

        System.out.print("Pilih layanan (1-3): ");
        int layanan = input.nextInt();
        data.setLayanan(layanan);

        System.out.print("Jumlah kendaraan: ");
        int jumlah = input.nextInt();
        data.setJumlah(jumlah);

        if (data.getLayanan() >= 1 && data.getLayanan() <= 3
                && data.getJumlah() > 0) {
            data.cetakStruk();
        } else {
            System.out.println("Pilihan layanan atau jumlah mobil salah.");
        }
    }
}
