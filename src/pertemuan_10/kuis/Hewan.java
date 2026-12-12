package pertemuan_10.kuis;

public abstract class Hewan {

    // Atribut private
    private String nama;
    private int umur;
    private String habitat;

    // Constructor
    public Hewan(String nama, int umur, String habitat) {
        this.nama = nama;
        this.umur = umur;
        this.habitat = habitat;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public String getHabitat() {
        return habitat;
    }

    // Menampilkan identitas hewan
    public void tampilkanIdentitas() {
        System.out.println("Nama Hewan : " + nama);
        System.out.println("Umur       : " + umur + " tahun");
        System.out.println("Habitat    : " + habitat);
    }

    // Method abstrak
    public abstract void caraMelindungiDiri();
}
