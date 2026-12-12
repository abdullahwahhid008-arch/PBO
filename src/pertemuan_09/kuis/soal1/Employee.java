package pertemuan_09.kuis.soal1;

// Superclass: menyimpan atribut dan method umum yang diwarisi ke subclass
public class Employee {
    protected String nama;
    protected int salary;

    // Constructor untuk menginisialisasi data dasar karyawan
    public Employee(String nama, int salary) {
        this.nama = nama;
        this.salary = salary;
    }

    // Method umum untuk menampilkan informasi dasar karyawan
    public void infoEmployee() {
        System.out.println("Nama   : " + nama);
        System.out.println("Salary : Rp " + salary);
    }
}