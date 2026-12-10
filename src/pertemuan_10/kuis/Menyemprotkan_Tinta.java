package kuis;

public class Menyemprotkan_Tinta extends Hewan {
    public Menyemprotkan_Tinta(String nama) {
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
