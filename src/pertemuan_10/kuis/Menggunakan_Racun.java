package kuis;

public class Menggunakan_Racun extends Hewan {
    public Menggunakan_Racun(String nama) {
        super(nama);
    }

    @Override
    public String suara() {
        return "Mengaum lembut";
    }

    @Override
    public String makan() {
        return "Memakan tumbuhan";
    }
}
