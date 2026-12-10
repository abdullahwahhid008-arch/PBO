package pertahanan;
public class Mengeluarkan_Bau extends Hewan {
    public Mengeluarkan_Bau(String nama, int umur,
            String jenisKelamin, String habitat) {
        super(nama, umur, jenisKelamin, habitat);
    }

    @Override
    public void bertahan() {
        System.out.println("Kemampuan : Mengeluarkan Bau");
        System.out.println(getNama()
                + " mengeluarkan bau menyengat untuk mengusir musuh.");
    }
}
