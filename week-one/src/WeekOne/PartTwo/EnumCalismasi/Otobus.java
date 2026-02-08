package WeekOne.PartTwo.EnumCalismasi;

public class Otobus {
    private Hedef varisNoktasi;
    private int kapasite;
    private Yolcu[] yolcular;
    private int yolcuSayisi;

    public Otobus(Hedef varisNoktasi, int kapasite) {
        this.varisNoktasi = varisNoktasi;
        this.kapasite = kapasite;
        this.yolcular = new  Yolcu[kapasite];
        this.yolcuSayisi = 0;
    }

    public Hedef getVarisNoktasi(){
        return varisNoktasi;
    }

    public void setVarisNoktasi(Hedef varisNoktasi){
        this.varisNoktasi = varisNoktasi;
    }

    public boolean insertPassenger(Yolcu yolcu){
        if (!yolcu.getHedef().equals(varisNoktasi)) {
            System.out.println("Hedefler eşleşmiyor");
            return false;
        }
        if (yolcuSayisi >= kapasite) {
            System.out.println("Otobüs dolu");
            return false;
        }

        yolcular[yolcuSayisi] = yolcu;
        yolcuSayisi++;
        System.out.println("Yolcu eklendi");
        return true;
        }

}
