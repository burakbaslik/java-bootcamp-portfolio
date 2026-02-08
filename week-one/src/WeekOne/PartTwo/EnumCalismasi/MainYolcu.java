package WeekOne.PartTwo.EnumCalismasi;

public class MainYolcu {

    public static void main(String[] args) {
        Otobus bus1 = new Otobus(Hedef.ISTANBUL, 2);

        bus1.insertPassenger(new Yolcu("Ali", Hedef.ISTANBUL));
        bus1.insertPassenger(new Yolcu("Veli", Hedef.ISTANBUL));
        bus1.insertPassenger(new Yolcu("Mehmet", Hedef.ISTANBUL));
    }
}
