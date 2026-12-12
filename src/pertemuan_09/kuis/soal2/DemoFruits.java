package pertemuan_09.kuis.soal2;

// Main / Demo class untuk menjalankan dan menguji inheritance Fruits
public class DemoFruits {
    public static void main(String[] args) {
        Apple apel = new Apple("Manis segar", "Merah");
        Banana pisang = new Banana("Manis lembut", "Matang sempurna");

        System.out.println("=== Data Apple ===");
        apel.tampilkanData();

        System.out.println("\n=== Data Banana ===");
        pisang.tampilkanData();
    }
}