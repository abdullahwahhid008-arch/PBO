import java.util.Scanner;

public class DiskonPembelian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah pembelian: Rp");
        long jumlahPembelian = input.nextLong();

        if (jumlahPembelian < 0) {
            System.out.println("Jumlah pembelian tidak boleh negatif.");
        } else {
            int persentaseDiskon;

            if (jumlahPembelian >= 500000) {
                persentaseDiskon = 10;
            } else {
                persentaseDiskon = 0;
            }

            long jumlahDiskon = jumlahPembelian * persentaseDiskon / 100;
            long totalBayar = jumlahPembelian - jumlahDiskon;

            System.out.println("Jumlah pembelian : Rp" + jumlahPembelian);
            System.out.println("Diskon           : " + persentaseDiskon + "%");
            System.out.println("Nominal diskon   : Rp" + jumlahDiskon);
            System.out.println("Total pembayaran : Rp" + totalBayar);
        }
    }
}
