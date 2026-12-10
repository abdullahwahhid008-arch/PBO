package pertahanan;
public class Menyemprotkan_Tinta extends Hewan {
    public Menyemprotkan_Tinta(String nama, int umur,
            String jenisKelamin, String habitat) {
        super(nama, umur, jenisKelamin, habitat);
    }

    @Override
    public void bertahan() {
        System.out.println("Kemampuan : Menyemprotkan Tinta");
        System.out.println(getNama()
                + " mengeluarkan tinta untuk menghindari musuh.");
    }
}
