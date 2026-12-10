
package pertahanan;

public class Menggunakan_Racun extends Hewan {

    public Menggunakan_Racun(String nama, int umur, String jenisKelamin, String habitat) {
        super(nama, umur, jenisKelamin, habitat);
    }

    @Override
    public void bertahan() {
        System.out.println("Kemampuan : Menggunakan Racun");
        System.out.println("Cara bertahan : Mengeluarkan atau menyalurkan racun saat terancam.");
        System.out.println("Fungsi racun   : Mengusir atau melumpuhkan pemangsa.");
        System.out.println(getNama() + " menggunakan racun untuk melindungi diri.");
    }
}
