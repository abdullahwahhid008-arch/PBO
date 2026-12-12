package pertemuan_09.kuis;

// Superclass
class Fruits {
    String namaBuah;
    String rasa;

    Fruits(String namaBuah, String rasa) {
        this.namaBuah = namaBuah;
        this.rasa = rasa;
    }

    void infoBuah() {
        System.out.println("Buah: " + namaBuah + " | Rasa: " + rasa);
    }
}

// Subclass 1
class Apple extends Fruits {
    String warnaKulit;

    Apple(String rasa, String warnaKulit) {
        super("Apel", rasa);
        this.warnaKulit = warnaKulit;
    }

    void tampilkanApple() {
        infoBuah();
        System.out.println("Warna Kulit: " + warnaKulit);
    }
}

// Subclass 2
class Mango extends Fruits {
    boolean sudahMatang;

    Mango(String rasa, boolean sudahMatang) {
        super("Mangga", rasa);
        this.sudahMatang = sudahMatang;
    }

    void tampilkanMango() {
        infoBuah();
        System.out.println("Status Matang: " + (sudahMatang ? "Matang" : "Mentah"));
    }
}

public class QuizFruits {
    public static void main(String[] args) {
        Apple apel = new Apple("Manis segar", "Merah");
        Mango mangga = new Mango("Manis harum", true);

        System.out.println("=== Info Apel ===");
        apel.tampilkanApple();

        System.out.println("\n=== Info Mangga ===");
        mangga.tampilkanMango();
    }
}