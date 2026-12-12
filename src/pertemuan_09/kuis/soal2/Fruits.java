package pertemuan_09.kuis.soal2;

// Superclass: menyimpan atribut dan method umum untuk semua jenis buah
public class Fruits {
    protected String namaBuah;
    protected String rasa;

    // Constructor superclass untuk menginisialisasi nama dan rasa buah
    public Fruits(String namaBuah, String rasa) {
        this.namaBuah = namaBuah;
        this.rasa = rasa;
    }

    // Method umum untuk menampilkan informasi dasar buah
    public void infoBuah() {
        System.out.println("Nama Buah : " + namaBuah);
        System.out.println("Rasa      : " + rasa);
    }
}