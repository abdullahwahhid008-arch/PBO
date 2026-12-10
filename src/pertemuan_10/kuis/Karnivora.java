package kuis;

public class Karnivora extends Hewan {
    public Karnivora(String nama) {
        super(nama);
    }

    @Override
    public String suara() {
        return "Mengaum";
    }

    @Override
    public String makan() {
        return "Memakan daging";
    }
}
