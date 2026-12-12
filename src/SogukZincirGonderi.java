public class SogukZincirGonderi extends Gonderi{
    private final int minSicaklik;

    public SogukZincirGonderi(  String takipNo,
                                String gonderen,
                                String alici,
                                double agirlikKg,
                                int minSicaklik) {
        super(takipNo,gonderen,alici,agirlikKg);

        if (minSicaklik < -30 || minSicaklik > 10) {
            throw new IllegalArgumentException("Minimum sıcaklık -30 ile 10 °C arasında olmalıdır.");
        }
        this.minSicaklik = minSicaklik;

    }
    @Override
    public double ucretHesapla() {
        return 90 + agirlikUcreti(15);
    }
    @Override
    public int teslimGunu() {
        return 2;
    }

    @Override
    public String toString(){
        return super.toString()
                + ", Tür: Soğuk zincir"
                + ", Minimum sıcaklık: " + minSicaklik + " °C";
    }
}
