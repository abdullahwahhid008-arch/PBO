package kuis;

public class Herbivora extends Hewan {
    public Herbivora(String nama) {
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
