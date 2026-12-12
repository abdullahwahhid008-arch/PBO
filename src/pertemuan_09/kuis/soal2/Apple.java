package pertemuan_09.kuis.soal2;

// Subclass 1: mewarisi Fruits dan menambahkan atribut warna kulit apel
public class Apple extends Fruits {
    private String warnaKulit;

    public Apple(String rasa, String warnaKulit) {
        super("Apel", rasa); // Memanggil constructor superclass Fruits
        this.warnaKulit = warnaKulit;
    }

    public void tampilkanData() {
        infoBuah(); // Memanggil method dari superclass
        System.out.println("Warna Kulit: " + warnaKulit);
    }
}