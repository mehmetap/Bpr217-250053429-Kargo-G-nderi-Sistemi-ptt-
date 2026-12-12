public class EkspresGonderi extends Gonderi {
    private final boolean ayniGun;

    public EkspresGonderi(String takipNo,String gonderen,String alici, double agirlikkg,boolean ayniGun){
        super(takipNo,gonderen,alici,agirlikkg);
        this.ayniGun=ayniGun;
    }
    public boolean isAyniGun(){
        return ayniGun;
    }
    @Override
    public double ucretHesapla() {
        double ayniGunUcreti = ayniGun ? 50:0;
        return 70 + agirlikUcreti(12) + ayniGunUcreti;
    }
    @Override
    public int teslimGunu() {
        return ayniGun ? 0:1;
    }

    @Override
    public String toString(){
        String teslimBilgisi = ayniGun ? "aynı gün " : "ertesi gün";
        return super.toString()+", Tür: Ekspres (" + teslimBilgisi + ")";
    }
}
