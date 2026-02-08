package WeekOne.PartFour.HomeWorkOne;

public class DataHomeworkMain {

    public static void main(String[] args) {
        DataStore ds = new InMemoryDataStore();

        ds.put("isim", "Burak");
        System.out.println("isim: " + ds.get("isim"));

        ds.put("isim", "Ahmet");
        System.out.println("isim: " + ds.get("isim"));

        System.out.println("soyisim: " + ds.get("soyisim"));
    }
}
