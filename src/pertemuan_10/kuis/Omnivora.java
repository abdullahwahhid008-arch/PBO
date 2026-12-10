package kuis;

public class Omnivora extends Hewan {
    public Omnivora(String nama) {
        super(nama);
    }

    @Override
    public String suara() {
        return "Bersiul atau mengeluarkan suara";
    }

    @Override
    public String makan() {
        return "Memakan tumbuhan dan daging";
    }
}
