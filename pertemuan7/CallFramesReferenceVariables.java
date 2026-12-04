public class CallFramesReferenceVariables {
    static class Pesanan {
        private String status;

        Pesanan(String status) {
            this.status = status;
        }
    }

    public static void main(String[] args) {
        Pesanan pesananCuci = new Pesanan("Belum dicuci");

        System.out.println("Status awal: " + pesananCuci.status);
        ubahStatus(pesananCuci);
        System.out.println("Status di main: " + pesananCuci.status);
    }

    static void ubahStatus(Pesanan dataPesanan) {
        dataPesanan.status = "Selesai dicuci";
        System.out.println("Status di method: " + dataPesanan.status);

        dataPesanan = new Pesanan("Pesanan baru");
        System.out.println("Data baru di method: " + dataPesanan.status);
    }
}
