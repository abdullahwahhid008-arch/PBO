package kuis;

public class Mengeluarkan_Bau extends Hewan {
    public Mengeluarkan_Bau(String nama) {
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
