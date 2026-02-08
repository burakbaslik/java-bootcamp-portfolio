package WeekOne.PartTwo.EnumCalismasi;

public class Yolcu {
    private String isim;
    private Hedef hedef;

    public Yolcu(String isim, Hedef hedef) {
        this.isim = isim;
        this.hedef = hedef;
    }

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public Hedef getHedef() {
        return hedef;
    }

    public void setHedef(Hedef hedef) {
        this.hedef = hedef;
    }
}
