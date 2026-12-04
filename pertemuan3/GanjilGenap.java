import java.util.Scanner;

public class GanjilGenap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama: ");
        int bilanganPertama = input.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        int bilanganKedua = input.nextInt();

        if (bilanganPertama % 2 == 0) {
            System.out.println(bilanganPertama + " adalah bilangan genap.");
        } else {
            System.out.println(bilanganPertama + " adalah bilangan ganjil.");
        }

        if (bilanganKedua % 2 == 0) {
            System.out.println(bilanganKedua + " adalah bilangan genap.");
        } else {
            System.out.println(bilanganKedua + " adalah bilangan ganjil.");
        }

    }
}
