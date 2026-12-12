package pertemuan_09.kuis.soal1;

/// Main / Demo class untuk menjalankan dan menguji inheritance Employee
public class DemoEmployee {
    public static void main(String[] args) {
        Lecturer dosen = new Lecturer("Budi Santoso", 8000000, 5000000);
        Manager manajer = new Manager("Rina Wijaya", 12000000, 3500000);

        System.out.println("=== Data Lecturer ===");
        dosen.tampilkanData();

        System.out.println("\n=== Data Manager ===");
        manajer.tampilkanData();
    }
}