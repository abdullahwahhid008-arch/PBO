package pertemuan_09.kuis.soal2;

// Subclass 2: mewarisi Fruits dan menambahkan atribut tingkat kematangan pisang
public class Banana extends Fruits {
    private String tingkatKematangan;

    public Banana(String rasa, String tingkatKematangan) {
        super("Pisang", rasa); // Memanggil constructor superclass Fruits
        this.tingkatKematangan = tingkatKematangan;
    }

    public void tampilkanData() {
        infoBuah(); // Memanggil method dari superclass
        System.out.println("Kematangan: " + tingkatKematangan);
    }
}