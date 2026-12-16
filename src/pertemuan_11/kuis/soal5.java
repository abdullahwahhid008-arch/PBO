package pertemuan_11.kuis;

import java.util.InputMismatchException;
import java.util.Scanner;

public class soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan bulat a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan bulat b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian: " + hasil);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa bilangan bulat!");
                sc.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("Error: Tidak bisa melakukan pembagian dengan nol (b = 0)!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
