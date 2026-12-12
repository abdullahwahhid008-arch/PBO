package pertemuan_09.kuis;

// Superclass
class Person {
    String nama;
    int umur;

    Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    void infoPerson() {
        System.out.println("Nama: " + nama + " | Umur: " + umur + " tahun");
    }
}

// Subclass 1
class Student extends Person {
    String nim;
    String jurusan;

    Student(String nama, int umur, String nim, String jurusan) {
        super(nama, umur);
        this.nim = nim;
        this.jurusan = jurusan;
    }

    void tampilkanStudent() {
        infoPerson();
        System.out.println("NIM: " + nim + " | Jurusan: " + jurusan);
    }
}

// Subclass 2
class Doctor extends Person {
    String spesialis;

    Doctor(String nama, int umur, String spesialis) {
        super(nama, umur);
        this.spesialis = spesialis;
    }

    void tampilkanDoctor() {
        infoPerson();
        System.out.println("Spesialis: " + spesialis);
    }
}

public class QuizPerson {
    public static void main(String[] args) {
        Student mhs = new Student("Rina", 20, "20240801001", "Teknik Informatika");
        Doctor dr = new Doctor("Andi", 38, "Penyakit Dalam");

        System.out.println("=== Data Student ===");
        mhs.tampilkanStudent();

        System.out.println("\n=== Data Doctor ===");
        dr.tampilkanDoctor();
    }
}