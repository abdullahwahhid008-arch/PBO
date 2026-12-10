import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class SistemPengelolaanLayananCuciMobil {
    static Scanner input = new Scanner(System.in);
    static final int MAKS_TRANSAKSI = 100;
    static TransaksiCuciMobil[] daftarTransaksi =
            new TransaksiCuciMobil[MAKS_TRANSAKSI];
    static int jumlahTransaksi = 0;
    static int idAntreanBerikutnya = 1;

    static final String[] DETAIL_PAKET = {
        "Cuci Reguler (Eksterior & Vakum)",
        "Cuci Salju (Snow Wash & Semir Ban)",
        "Cuci Lengkap (Full Detailing & Wax)"
    };
    static final int[] HARGA_PAKET = {45000, 60000, 100000};
    static final DateTimeFormatter FORMAT_TANGGAL =
            DateTimeFormatter.ofPattern("dd/MM/uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    public static void main(String[] args) {
        boolean selesai = false;
        boolean menuPertama = true;
        while (!selesai) {
            if (!menuPertama) {
                System.out.println();
            }
            tampilkanMenu();
            menuPertama = false;
            int pilihan = inputAngka("Pilih menu: ");
            switch (pilihan) {
                case 1:
                    tampilkanPaketLayanan();
                    break;
                case 2:
                    daftarCuciMobil();
                    break;
                case 3:
                    lihatAntrean();
                    break;
                case 4:
                    batalkanAntrean();
                    break;
                case 5:
                    System.out.println(
                            "Terima kasih telah menggunakan layanan kami!");
                    selesai = true;
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia!");
            }
        }

        input.close();
    }

    static void tampilkanMenu() {
        System.out.println("=== SISTEM PENGELOLAAN LAYANAN CUCI MOBIL ===");
        System.out.println("1. Lihat Paket Layanan");
        System.out.println("2. Daftar Cuci Mobil");
        System.out.println("3. Lihat Antrean Cuci");
        System.out.println("4. Batalkan Antrean");
        System.out.println("5. Keluar");
    }

    static void tampilkanPaketLayanan() {
        System.out.println("\n=== DAFTAR PAKET LAYANAN CUCI MOBIL ===");
        System.out.printf("1. %-37s - Rp%d%n",
                DETAIL_PAKET[0], HARGA_PAKET[0]);
        System.out.printf("2. %-37s - Rp%d%n",
                DETAIL_PAKET[1], HARGA_PAKET[1]);
        System.out.printf("3. %-37s - Rp%d%n",
                DETAIL_PAKET[2], HARGA_PAKET[2]);
        System.out.println(
                "Tersedia 3 Bilik Cuci (Bilik 1 - 3) | "
                + "Durasi pengerjaan: 1 jam/mobil");
    }

    static void daftarCuciMobil() {
        if (jumlahTransaksi == MAKS_TRANSAKSI) {
            System.out.println("Antrean cuci sedang penuh.");
            return;
        }

        tampilkanPaketLayanan();
        System.out.println();

        System.out.print("Nama Pelanggan        : ");
        String nama = input.nextLine().trim();
        System.out.print("Plat Nomor (tanpa spasi): ");
        String platNomor = input.nextLine().trim();
        if (nama.isEmpty() || platNomor.isEmpty()
                || platNomor.matches(".*\\s+.*")) {
            System.out.println("Nama dan plat nomor harus diisi tanpa spasi.");
            return;
        }

        int pilihanPaket = inputRentang("Pilih Paket (1-3)     : ", 1, 3);
        int bilik = inputRentang("Pilih Bilik Cuci (1-3): ", 1, 3);
        LocalDate tanggal = inputTanggal();
        int jamMasuk = inputRentang("Jam Masuk (8-20)      : ", 8, 20);

        if (!bilikTersedia(bilik, tanggal, jamMasuk)) {
            System.out.println("Bilik tersebut sudah memiliki antrean pada waktu itu.");
            return;
        }

        TransaksiCuciMobil transaksi = new TransaksiCuciMobil(
                idAntreanBerikutnya++, nama, platNomor,
                bilik, tanggal, jamMasuk, pilihanPaket);
        daftarTransaksi[jumlahTransaksi] = transaksi;
        jumlahTransaksi++;

        System.out.println("\nPendaftaran cuci mobil berhasil!");
        transaksi.tampilkanStruk();
    }

    static LocalDate inputTanggal() {
        while (true) {
            System.out.print("Tanggal (DD/MM/YYYY)  : ");
            String nilai = input.nextLine().trim();
            try {
                return LocalDate.parse(nilai, FORMAT_TANGGAL);
            } catch (DateTimeParseException e) {
                System.out.println("Format tanggal tidak valid. Contoh: 04/12/2026");
            }
        }
    }

    static boolean bilikTersedia(int bilik, LocalDate tanggal, int jamMasuk) {
        for (int i = 0; i < jumlahTransaksi; i++) {
            TransaksiCuciMobil transaksi = daftarTransaksi[i];
            if (transaksi.getBilik() == bilik
                    && transaksi.getTanggal().equals(tanggal)
                    && transaksi.getJamMasuk() == jamMasuk) {
                return false;
            }
        }
        return true;
    }

    static void lihatAntrean() {
        System.out.println("\n=== DAFTAR ANTREAN CUCI MOBIL ===");
        if (jumlahTransaksi == 0) {
            System.out.println("Belum ada antrean cuci mobil.");
            return;
        }

        for (int i = 0; i < jumlahTransaksi; i++) {
            daftarTransaksi[i].tampilkanAntrean();
        }
    }

    static void batalkanAntrean() {
        System.out.println("\n=== BATALKAN ANTREAN CUCI MOBIL ===");
        if (jumlahTransaksi == 0) {
            System.out.println("Belum ada antrean yang dapat dibatalkan.");
            return;
        }

        lihatAntrean();
        int id = inputAngka("Masukkan ID antrean yang dibatalkan: ");
        int indeks = -1;
        for (int i = 0; i < jumlahTransaksi; i++) {
            if (daftarTransaksi[i].getId() == id) {
                indeks = i;
                break;
            }
        }

        if (indeks == -1) {
            System.out.println("ID antrean tidak ditemukan.");
            return;
        }

        for (int i = indeks; i < jumlahTransaksi - 1; i++) {
            daftarTransaksi[i] = daftarTransaksi[i + 1];
        }
        daftarTransaksi[--jumlahTransaksi] = null;
        System.out.println("Antrean berhasil dibatalkan.");
    }

    static int inputAngka(String pesan) {
        while (true) {
            System.out.print(pesan);
            String nilai = input.nextLine();
            try {
                return Integer.parseInt(nilai);
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang benar!");
            }
        }
    }

    static int inputRentang(String pesan, int minimum, int maksimum) {
        while (true) {
            int nilai = inputAngka(pesan);
            if (nilai >= minimum && nilai <= maksimum) {
                return nilai;
            }
            System.out.println("Masukkan angka dari " + minimum
                    + " sampai " + maksimum + ".");
        }
    }
}

class Transaksi {
    private int id;
    private String namaPelanggan;
    private String platNomor;
    private int bilik;
    private LocalDate tanggal;
    private int jamMasuk;

    public Transaksi(int id, String namaPelanggan, String platNomor,
                     int bilik, LocalDate tanggal, int jamMasuk) {
        this.id = id;
        this.namaPelanggan = namaPelanggan;
        this.platNomor = platNomor;
        this.bilik = bilik;
        this.tanggal = tanggal;
        this.jamMasuk = jamMasuk;
    }

    public int getId() {
        return id;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public int getBilik() {
        return bilik;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public int getJamMasuk() {
        return jamMasuk;
    }

    public void tampilkanData() {
        System.out.println("ID Antrean : " + id);
        System.out.println("Nama       : " + namaPelanggan);
        System.out.println("Plat Nomor : " + platNomor);
    }
}

class TransaksiCuciMobil extends Transaksi {
    private int pilihanPaket;
    private static final String[] NAMA_PAKET = {
        "Cuci Reguler", "Cuci Salju", "Cuci Lengkap"
    };
    private static final int[] HARGA_PAKET = {45000, 60000, 100000};

    public TransaksiCuciMobil(int id, String namaPelanggan, String platNomor,
                              int bilik, LocalDate tanggal, int jamMasuk,
                              int pilihanPaket) {
        super(id, namaPelanggan, platNomor, bilik, tanggal, jamMasuk);
        this.pilihanPaket = pilihanPaket;
    }

    public int getPilihanPaket() {
        return pilihanPaket;
    }

    public void setPilihanPaket(int pilihanPaket) {
        this.pilihanPaket = pilihanPaket;
    }

    public String getNamaPaket() {
        return NAMA_PAKET[pilihanPaket - 1];
    }

    public int getHargaPaket() {
        return HARGA_PAKET[pilihanPaket - 1];
    }

    public String getJamSelesai() {
        return (getJamMasuk() + 1) + ":00";
    }

    public int hitungTotal() {
        return getHargaPaket();
    }

    public void tampilkanStruk() {
        super.tampilkanData();
        System.out.println("Paket      : " + getNamaPaket());
        System.out.println("Bilik Cuci : Bilik " + getBilik());
        System.out.println("Tanggal    : " + getTanggal().format(
                DateTimeFormatter.ofPattern("dd/MM/uuuu")));
        System.out.println("Jam        : " + getJamMasuk() + ":00 - "
                + getJamSelesai());
        System.out.println("Total Biaya: Rp" + hitungTotal());
    }

    public void tampilkanAntrean() {
        System.out.println("ID: " + getId()
                + " | Nama: " + getNamaPelanggan()
                + " | Plat: " + getPlatNomor()
                + " | Paket: " + getNamaPaket()
                + " | Bilik: " + getBilik()
                + " | Tanggal: " + getTanggal().format(
                        DateTimeFormatter.ofPattern("dd/MM/uuuu"))
                + " | Jam: " + getJamMasuk() + ":00-" + getJamSelesai()
                + " | Total: Rp" + hitungTotal());
    }
}
