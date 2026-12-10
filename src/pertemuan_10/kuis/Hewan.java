package kuis;

public class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("Suara: " + suara());
        System.out.println("Makanan: " + makan());
    }

    public String suara() {
        return "Hewan mengeluarkan suara";
    }

    public String makan() {
        return "Hewan mencari makanan";
    }
}
