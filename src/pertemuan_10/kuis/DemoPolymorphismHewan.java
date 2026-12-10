package kuis;

public class DemoPolymorphismHewan {
    public static void main(String[] args) {
        Hewan[] daftarHewan = {
            new Herbivora("Kambing"),
            new Karnivora("Harimau"),
            new Omnivora("Ayam")
        };

        System.out.println("=== DEMO POLYMORPHISM HEWAN ===");

        for (Hewan hewan : daftarHewan) {
            System.out.println("-------------------------");
            hewan.tampilkanInfo();
        }
    }
}
