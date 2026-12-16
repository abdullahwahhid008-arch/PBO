public class LayananCuci {
    private String namaPaket;
    private double tarifDasar;

    public LayananCuci(String namaPaket, double tarifDasar) {
        this.namaPaket = namaPaket;
        this.tarifDasar = tarifDasar;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public double getTarifDasar() {
        return tarifDasar;
    }

    public String infoPaket() {
        return namaPaket + " (Rp" + (long) tarifDasar + ")";
    }
}
