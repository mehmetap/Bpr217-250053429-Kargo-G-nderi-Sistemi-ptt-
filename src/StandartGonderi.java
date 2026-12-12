public class StandartGonderi extends Gonderi {
    public StandartGonderi(String takipNo,String gonderen,String alici,double agirlikkg){
        super(takipNo,gonderen,alici,agirlikkg);
    }
    @Override
    public double ucretHesapla(){
        return 40 + agirlikUcreti(8);
    }
    @Override
    public int teslimGunu(){
        return 3;
    }
    @Override
    public String toString(){
        return super.toString()+",tür:Standart";
    }
}
