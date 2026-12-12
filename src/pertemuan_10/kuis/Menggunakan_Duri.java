
package pertemuan_10.kuis;

public class Menggunakan_Duri extends Hewan {

    // Constructor
    public Menggunakan_Duri(String nama, int umur, String habitat) {
        super(nama, umur, habitat);
    }

    // Implementasi pertahanan menggunakan duri
    @Override
    public void caraMelindungiDiri() {
        System.out.println("Jenis Pertahanan : Duri");
        System.out.println(getNama() + " menggunakan duri untuk melindungi tubuhnya.");
    }
}
