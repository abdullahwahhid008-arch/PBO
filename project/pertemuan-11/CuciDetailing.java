class CuciDetailing11 extends LayananCuci11 implements BisaDiskon11 {
    private int jumlahTahap;

    public CuciDetailing11(String namaLayanan, double tarifDasar, int jumlahTahap) {
        super(namaLayanan, tarifDasar);
        if (jumlahTahap < 1) {
            throw new IllegalArgumentException("Jumlah tahap detailing minimal 1.");
        }
        this.jumlahTahap = jumlahTahap;
    }

    @Override
    public double hitungBiaya() {
        return tarifDasar + (jumlahTahap * 30000);
    }

    @Override
    public double hitungDiskon(double totalBiaya) throws IllegalArgumentException {
        if (totalBiaya < 0) {
            throw new IllegalArgumentException("Total biaya tidak boleh negatif.");
        }
        return totalBiaya * 0.15;
    }
}
