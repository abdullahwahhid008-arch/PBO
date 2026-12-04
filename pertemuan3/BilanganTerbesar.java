import java.util.Scanner;

public class BilanganTerbesar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama: ");
        double bilanganPertama = input.nextDouble();

        System.out.print("Masukkan bilangan kedua: ");
        double bilanganKedua = input.nextDouble();

        if (bilanganPertama > bilanganKedua) {
            System.out.println("Bilangan terbesar adalah: " + bilanganPertama);
        } else if (bilanganKedua > bilanganPertama) {
            System.out.println("Bilangan terbesar adalah: " + bilanganKedua);
        } else {
            System.out.println("Kedua bilangan sama besar: " + bilanganPertama);
        }
    }
}
