public class UluslararasıGonderi extends Gonderi {
    private  final String ulke;
    private  final double gumrukbedeli;

    public UluslararasıGonderi(String takipNo,
                               String gonderen,
                               String alici,
                               double agirlikKg,
                               String ulke,
                               double gumrukBedeli){
        super(takipNo,gonderen,alici,agirlikKg);

        if(ulke == null || ulke.isBlank()){
            throw new IllegalArgumentException("ülke boş olamaz!");
        }
        if (gumrukBedeli < 0){
            throw new IllegalArgumentException("gümrük bedeli negatif olamaz!!");
        }
        this.ulke = ulke;
        this.gumrukbedeli = gumrukBedeli;
    }
    @Override
    public double ucretHesapla(){
        return 150 + agirlikUcreti(25)  + gumrukbedeli;
    }
    @Override
    public int teslimGunu(){
        return 7;
    }
    @Override
    public String toString() {
        return super.toString()
                + ", Tür: Uluslararası"
                + ", Ülke: " + ulke
                + ", Gümrük bedeli: " + gumrukbedeli + " TL";
}    }


