public class CallFramesSimpleVariables {
    public static void main(String[] args) {
        int saldo = 100000;

        System.out.println("Frame main: saldo = Rp" + saldo);
        bayarCuci(saldo, 25000);
        System.out.println("Frame main setelah pemanggilan: saldo = Rp" + saldo);
    }

    private static void bayarCuci(int saldo, int biaya) {
        int sisaSaldo = saldo - biaya;

        System.out.println("Frame bayarCuci:");
        System.out.println("  parameter saldo = Rp" + saldo);
        System.out.println("  parameter biaya = Rp" + biaya);
        System.out.println("  variabel lokal sisaSaldo = Rp" + sisaSaldo);

        saldo = sisaSaldo;
        System.out.println("  saldo pada frame bayarCuci setelah diubah = Rp" + saldo);
    }
}
