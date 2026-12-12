public abstract class Gonderi {
    private final String takipNo;
    private final String gonderen;
    private final String alici;
    private final double agirlikkg;

    public Gonderi(String takipNo, String gonderen, String alici, double agirlikKg) {
        if (takipNo == null
                || !takipNo.startsWith("KG")
                || takipNo.length() != 8) {throw new IllegalArgumentException(
                "Takip numarası null olamaz, KG ile başlamalı ve 8 karakter olmalıdır.");
        }
        if (gonderen == null || gonderen.isBlank()){
            throw new IllegalArgumentException("gönderen boş olamaz.");
        }
        if (alici == null || alici.isBlank()){
            throw new IllegalArgumentException("Alıcı boş olamaz.");
        }
        if (agirlikKg <= 0 || agirlikKg > 50){
            throw new IllegalArgumentException("Ağırlık 0'dan büyük ve en fazla 50 kg olmalıdır.");
        }
        this.takipNo = takipNo;
        this.gonderen = gonderen;
        this.alici = alici;
        this.agirlikkg = agirlikKg;
    }
    public String getTakipNo() {
        return takipNo;
    }
    public String getGonderen() {
        return gonderen;
    }
    public String getAlici() {
        return alici;
    }
    public double getAgirlikKg() {
        return agirlikkg;
    }
    public abstract double ucretHesapla();

    public abstract int teslimGunu();

    protected double agirlikUcreti(double kgBasinaUcret) {
        return agirlikkg * kgBasinaUcret;
    }
    public double ucretHesapla(double indirimYuzdesi) {
        if (indirimYuzdesi < 0 || indirimYuzdesi > 50) {
            throw new IllegalArgumentException("indirim yüzde 0 ile 50 arası olmalıdır.");


        }
        return ucretHesapla() * (1 - indirimYuzdesi / 100);
    }

@Override
    public String toString() {
        return "takipNo: " + takipNo + ", gonderen: " + gonderen + ", alici: " + alici + ",agırlık:"+ agirlikkg + "kg";
}
public final void etiketYazdir(){
        System.out.println("+------------------------+");
        System.out.println("KARGO GÖNDERİ ETİKETİ");
        System.out.println("+-------------------------+");
        System.out.println("Takip No: " + takipNo);
        System.out.println("ALICI: " + alici);
        System.out.println("ÜCRET:"+ ucretHesapla()+ "TL");
        System.out.println("teslimGunu: " + teslimGunu());




}





}
