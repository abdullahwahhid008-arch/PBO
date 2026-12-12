package pertemuan_09.kuis.soal3;

// Subclass 1: mewarisi Person dan menambahkan atribut nim serta jurusan
public class Student extends Person {
    private String nim;
    private String jurusan;

    public Student(String nama, int umur, String nim, String jurusan) {
        super(nama, umur); // Memanggil constructor superclass Person
        this.nim = nim;
        this.jurusan = jurusan;
    }

    public void tampilkanData() {
        infoPerson(); // Memanggil method dari superclass
        System.out.println("NIM  : " + nim);
        System.out.println("Prodi: " + jurusan);
    }
}