public class TypicalCallingSequence {
    public static void main(String[] args) {
        System.out.println("1. main mulai");
        String struk = buatStruk("Rina", 2);
        System.out.println("5. main menerima hasil: " + struk);
        System.out.println("6. main selesai");
    }

    private static String buatStruk(String nama, int jumlahKendaraan) {
        System.out.println("2. buatStruk dipanggil untuk " + nama);
        int total = hitungTotal(jumlahKendaraan);
        String hasil = nama + " membayar Rp" + total;
        System.out.println("4. buatStruk mengembalikan hasil");
        return hasil;
    }

    private static int hitungTotal(int jumlahKendaraan) {
        System.out.println("3. hitungTotal dipanggil");
        return 25000 * jumlahKendaraan;
    }
}
 