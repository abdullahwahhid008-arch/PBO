package pertemuan_09.kuis.soal3;

// Superclass: menyimpan atribut dan method umum untuk setiap individu
public class Person {
    protected String nama;
    protected int umur;

    // Constructor superclass untuk menginisialisasi nama dan umur
    public Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    // Method umum untuk menampilkan informasi dasar seseorang
    public void infoPerson() {
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur + " tahun");
    }
}