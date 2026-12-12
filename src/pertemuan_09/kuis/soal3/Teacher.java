package pertemuan_09.kuis.soal3;

// Subclass 2: mewarisi Person dan menambahkan atribut mata pelajaran yang diampu
public class Teacher extends Person {
    private String mataPelajaran;

    public Teacher(String nama, int umur, String mataPelajaran) {
        super(nama, umur); // Memanggil constructor superclass Person
        this.mataPelajaran = mataPelajaran;
    }

    public void tampilkanData() {
        infoPerson(); // Memanggil method dari superclass
        System.out.println("Mapel: " + mataPelajaran);
    }
}