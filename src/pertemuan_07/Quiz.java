import java.util.Scanner;

public class Quiz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Quiz PBO - Pertemuan 7");
        System.out.println("Apa fungsi method main dalam Java?");
        System.out.println("1. Menjalankan program");
        System.out.println("2. Menghapus class");
        System.out.println("3. Membuat folder");

        System.out.print("Jawaban: ");
        int jawaban = input.nextInt();

        if (jawaban == 1) {
            System.out.println("Jawaban benar!");
        } else {
            System.out.println("Jawaban belum tepat.");
        }

        input.close();
    }
}
