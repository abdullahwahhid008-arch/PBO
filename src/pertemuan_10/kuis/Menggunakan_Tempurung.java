
package pertemuan_10.kuis;

public class Menggunakan_Tempurung extends Hewan {

    // Constructor
    public Menggunakan_Tempurung(String nama, int umur, String habitat) {
        super(nama, umur, habitat);
    }

    // Implementasi pertahanan menggunakan tempurung
    @Override
    public void caraMelindungiDiri() {
        System.out.println("Jenis Pertahanan : Tempurung");
        System.out.println(getNama() + " masuk ke dalam tempurung untuk menghindari bahaya.");
    }
}