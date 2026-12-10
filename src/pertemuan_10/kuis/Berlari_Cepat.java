package kuis;

public class Berlari_Cepat extends Hewan {
    public Berlari_Cepat(String nama) {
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
