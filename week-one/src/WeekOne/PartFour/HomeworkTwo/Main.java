package WeekOne.PartFour.HomeworkTwo;

public class Main {
    public static void main(String[] args) {
        try {
            FileDataStore store = new FileDataStore();

            // Süresiz veri ekleme
            store.put("site", "stackoverflow");
            System.out.println("site: " + store.get("site"));

            // TTL ile veri ekleme
            store.put("temp", "geçici veri", 5);
            System.out.println("temp (ilk): " + store.get("temp"));


            Thread.sleep(6000);
            System.out.println(store.get("site"));

            System.out.println("temp (son): " + store.get("temp"));


        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
}

