package pertemuan_09.kuis.soal3;

// Main / Demo class untuk menjalankan dan menguji inheritance Person
public class DemoPerson {
    public static void main(String[] args) {
        Student mahasiswa = new Student("Rina Putri", 20, "20240801001", "Teknik Informatika");
        Teacher guru = new Teacher("Hendra Kusuma", 36, "Pemrograman Berorientasi Objek");

        System.out.println("=== Data Student ===");
        mahasiswa.tampilkanData();

        System.out.println("\n=== Data Teacher ===");
        guru.tampilkanData();
    }
}