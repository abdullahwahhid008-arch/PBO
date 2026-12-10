package pertahanan;
public class Berlari_Cepat extends Hewan {
    public Berlari_Cepat(String nama, int umur,
            String jenisKelamin, String habitat) {
        super(nama, umur, jenisKelamin, habitat);
    }

    @Override
    public void bertahan() {
        System.out.println("Kemampuan : Berlari Cepat");
        System.out.println(getNama()
                + " melarikan diri dari musuh dengan berlari cepat.");
    }
}
