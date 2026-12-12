package pertemuan_09.kuis;

// Superclass
class Employee {
    String nama;
    int salary;

    Employee(String nama, int salary) {
        this.nama = nama;
        this.salary = salary;
    }

    void infoEmployee() {
        System.out.println("Nama   : " + nama);
        System.out.println("Salary : " + salary);
    }
}

// Subclass 1 (mirip contoh modul)
class Lecturer extends Employee {
    int benefits;

    Lecturer(String nama, int salary, int benefits) {
        super(nama, salary);
        this.benefits = benefits;
    }

    void tampilkanData() {
        infoEmployee();
        System.out.println("Benefit: " + benefits);
    }
}

// Subclass 2 (tambahan turunan lain)
class Staff extends Employee {
    int overtime;

    Staff(String nama, int salary, int overtime) {
        super(nama, salary);
        this.overtime = overtime;
    }

    void tampilkanData() {
        infoEmployee();
        System.out.println("Lembur : " + overtime);
    }
}

public class QuizEmployee {
    public static void main(String[] args) {
        Lecturer dosen = new Lecturer("Budi", 8000000, 5000000);
        Staff admin = new Staff("Siti", 5500000, 750000);

        System.out.println("=== Data Lecturer ===");
        dosen.tampilkanData();

        System.out.println("\n=== Data Staff ===");
        admin.tampilkanData();
    }
}