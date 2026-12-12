package pertemuan_09.kuis.soal1;

// Subclass 2: mewarisi Employee dan menambahkan atribut bonus kinerja (bonus)
public class Manager extends Employee {
    private int bonus;

    public Manager(String nama, int salary, int bonus) {
        super(nama, salary); // Memanggil constructor superclass Employee
        this.bonus = bonus;
    }

    public void tampilkanData() {
        infoEmployee(); // Memanggil method dari superclass
        System.out.println("Bonus  : Rp " + bonus);
    }
}