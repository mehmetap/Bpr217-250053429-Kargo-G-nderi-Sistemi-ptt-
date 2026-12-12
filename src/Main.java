public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 2 | MehmetCan Sütsatan | 250053429");
        Gonderi[] gonderiler = new Gonderi[8];


        gonderiler[0] = new StandartGonderi("KG000001","johni deap","tony montana",2);
        gonderiler[1] =new StandartGonderi("KG000002","vedat muric","aziz yıldırım",3.5);

        gonderiler[2] = new EkspresGonderi("KG000003" ,"ahmet adin", "gülsüm kırmaz", 2.0,true);
        gonderiler[3] = new EkspresGonderi("KG000004" ,"fatma demir ", "büşra fatsoy", 1.5,false);

        gonderiler[4] = new SogukZincirGonderi("KG000005" ,"Ali Kaya", "demir poyraz", 2.0,-10);
        gonderiler[5] = new SogukZincirGonderi("KG000006", "Ali Kaya", "Ayşe Demir", 2.0,+5);

        gonderiler[6] = new UluslararasıGonderi("KG000007","hasan koyun","emma wilson",2,"İngiltere",30);
        gonderiler[7] = new UluslararasıGonderi("KG000008", "fatih yıldırım", "ahtur morgen",1.5, "Fransa",0.0);

        double toplamCiro = 0;
        double enPahaliUcret = -1;
        String enPahaliTakipNo = "1";
        int toplamTeslimatGunu =0;

        for(int indis =0; indis < gonderiler.length;indis++){
            Gonderi gonderi = gonderiler[indis];

            gonderi.etiketYazdir();
            System.out.println(gonderi);

            double gonderiUcreti = gonderi.ucretHesapla();
            toplamCiro += gonderiUcreti;
            toplamTeslimatGunu += gonderi.teslimGunu();


            if (gonderiUcreti > enPahaliUcret) {
                enPahaliUcret = gonderiUcreti;
                enPahaliTakipNo = gonderi.getTakipNo();

            }
        }

        double ortalamaTeslimatGunu =
                (double) toplamTeslimatGunu /gonderiler.length;

        System.out.println("Toplam ciro: " + toplamCiro + " TL");
        System.out.println("En Pahali: " + enPahaliUcret + " TL");
        System.out.println("Ortalama: " + ortalamaTeslimatGunu);

        int ayniGunEkspresSayisi = 0;

        for (int indis = 0; indis < gonderiler.length; indis++) {
            if (gonderiler[indis] instanceof EkspresGonderi) {
                EkspresGonderi ekspres =
                        (EkspresGonderi) gonderiler[indis];

                if (ekspres.isAyniGun()) {
                    ayniGunEkspresSayisi++;
                }
            }
        }

        System.out.println("Aynı gün teslim edilecek ekspres gönderi sayısı: " + ayniGunEkspresSayisi);

        System.out.println("İlk gönderinin %15 indirimli ücreti: " + gonderiler[0].ucretHesapla(15) + " TL");

    }
}