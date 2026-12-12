package pertemuan_09.kuis.soal1;

// Subclass 1: mewarisi Employee dan menambahkan atribut tunjangan dosen (benefits)
public class Lecturer extends Employee {
    private int benefits;

    public Lecturer(String nama, int salary, int benefits) {
        super(nama, salary); // Memanggil constructor superclass Employee
        this.benefits = benefits;
    }

    public void tampilkanData() {
        infoEmployee(); // Memanggil method dari superclass
        System.out.println("Benefit: Rp " + benefits);
    }
}