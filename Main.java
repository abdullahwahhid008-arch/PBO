
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    static ArrayList<Layanan> daftarJasa = new ArrayList<>();
    static ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();

    public static void main(String[] args) {

        isiJasa();

        int pilihan;

        do {
            System.out.println("\n====================================");
            System.out.println(" SISTEM MANAJEMEN FOTOKOPI");
            System.out.println("       DAN PERCETAKAN");
            System.out.println("====================================");
            System.out.println("1. Daftar Jasa");
            System.out.println("2. Tambah Transaksi");
            System.out.println("3. Riwayat Transaksi");
            System.out.println("4. Total Pendapatan");
            System.out.println("0. Keluar");

            pilihan = bacaAngka("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tampilkanJasa();
                    break;

                case 2:
                    tambahTransaksi();
                    break;

                case 3:
                    tampilkanRiwayat();
                    break;

                case 4:
                    tampilkanPendapatan();
                    break;

                case 0:
                    System.out.println("Terima kasih.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia.");
            }

        } while (pilihan != 0);
    }

    // SESI 2: Variable, Method, Expression
    private static void isiJasa() {

        daftarJasa.add(
            new Fotokopi("J001", "Fotokopi Hitam Putih", 300)
        );

        daftarJasa.add(
            new Cetak("J002", "Print Hitam Putih", 500)
        );

        daftarJasa.add(
            new Cetak("J003", "Print Warna", 1500)
        );

        daftarJasa.add(
            new Finishing("J004", "Laminasi", 5000)
        );

        daftarJasa.add(
            new Finishing("J005", "Jilid", 7000)
        );
    }

    private static void tampilkanJasa() {

        System.out.println("\n--- DAFTAR JASA ---");

        for (int i = 0; i < daftarJasa.size(); i++) {

            Layanan jasa = daftarJasa.get(i);

            System.out.println(
                (i + 1) + ". " +
                jasa.getNama() +
                " - Rp" + jasa.getHarga() +
                " (" + jasa.getKategori() + ")"
            );
        }
    }

    // SESI 3: Control Statement
    // SESI 4: Function and Parameter
    private static void tambahTransaksi() {

        System.out.print("Nama pelanggan: ");
        String nama = input.nextLine();

        if (nama.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong.");
            return;
        }

        tampilkanJasa();

        int pilihanJasa = bacaAngka("Pilih jasa: ");

        if (pilihanJasa < 1 ||
            pilihanJasa > daftarJasa.size()) {

            System.out.println("Pilihan jasa tidak valid.");
            return;
        }

        int jumlah = bacaAngka("Jumlah lembar/unit: ");

        if (jumlah <= 0) {
            System.out.println("Jumlah harus lebih dari 0.");
            return;
        }

        Layanan jasaDipilih =
            daftarJasa.get(pilihanJasa - 1);

        Transaksi transaksi =
            new Transaksi(nama, jasaDipilih, jumlah);

        daftarTransaksi.add(transaksi);

        System.out.println("\nTransaksi berhasil!");

        transaksi.cetakNota();
    }

    private static void tampilkanRiwayat() {

        if (daftarTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        System.out.println("\n--- RIWAYAT TRANSAKSI ---");

        for (Transaksi transaksi : daftarTransaksi) {
            transaksi.tampilkanData();
        }
    }

    private static void tampilkanPendapatan() {

        int total = 0;

        for (Transaksi transaksi : daftarTransaksi) {
            total += transaksi.getTotal();
        }

        System.out.println("Total pendapatan: Rp" + total);
    }

    // SESI 4: Method dengan parameter
    private static int bacaAngka(String pesan) {

        while (true) {

            System.out.print(pesan);

            try {
                return Integer.parseInt(input.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang benar.");
            }
        }
    }

    // SESI 5: Encapsulation
    // SESI 8-9: Interface dan Polymorphism
    interface Layanan {

        String getKode();

        String getNama();

        int getHarga();

        String getKategori();
    }

    // Tidak menggunakan extends
    static class Fotokopi implements Layanan {

        private String kode;
        private String nama;
        private int harga;

        public Fotokopi(String kode, String nama, int harga) {
            this.kode = kode;
            this.nama = nama;
            this.harga = harga;
        }

        public String getKode() {
            return kode;
        }

        public String getNama() {
            return nama;
        }

        public int getHarga() {
            return harga;
        }

        public String getKategori() {
            return "Fotokopi";
        }
    }

    static class Cetak implements Layanan {

        private String kode;
        private String nama;
        private int harga;

        public Cetak(String kode, String nama, int harga) {
            this.kode = kode;
            this.nama = nama;
            this.harga = harga;
        }

        public String getKode() {
            return kode;
        }

        public String getNama() {
            return nama;
        }

        public int getHarga() {
            return harga;
        }

        public String getKategori() {
            return "Percetakan";
        }
    }

    static class Finishing implements Layanan {

        private String kode;
        private String nama;
        private int harga;

        public Finishing(String kode, String nama, int harga) {
            this.kode = kode;
            this.nama = nama;
            this.harga = harga;
        }

        public String getKode() {
            return kode;
        }

        public String getNama() {
            return nama;
        }

        public int getHarga() {
            return harga;
        }

        public String getKategori() {
            return "Finishing";
        }
    }

    // SESI 6: Implementasi Encapsulation
    // Composition: Transaksi memiliki Layanan
    static class Transaksi {

        private String namaPelanggan;
        private Layanan jasa;
        private int jumlah;

        public Transaksi(
            String namaPelanggan,
            Layanan jasa,
            int jumlah
        ) {

            this.namaPelanggan = namaPelanggan;
            this.jasa = jasa;
            this.jumlah = jumlah;
        }

        public int getTotal() {

            return jasa.getHarga() * jumlah;
        }

        public void cetakNota() {

            System.out.println("\n========== NOTA ==========");
            System.out.println("Pelanggan: " + namaPelanggan);
            System.out.println("Jasa: " + jasa.getNama());
            System.out.println("Harga: Rp" + jasa.getHarga());
            System.out.println("Jumlah: " + jumlah);
            System.out.println("Total: Rp" + getTotal());
            System.out.println("=========================");
        }

        public void tampilkanData() {

            System.out.println(
                namaPelanggan + " | " +
                jasa.getNama() + " | " +
                jumlah + " unit | Rp" +
                getTotal()
            );
        }
    }
}
