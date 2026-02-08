package WeekOne.PartFour.HomeWorkTwoIptal;

public class DataHomeworkMain {

    public static void printValue(DataStore ds, String key) {
        try {
            String val = ds.get(key);
            if (val != null) {
                System.out.println("Key: " + key + ", Value: " + val);
            } else {
                System.out.println("Key: " + key + " bulunamadı.");
            }
        } catch (RuntimeException e) {
            System.out.println("HATA: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Aşağıdan dilediğini seçebilirsin:

        // In-memory
        //DataStore ds = new InMemoryDataStore();

        // File-based
        // DataStore ds = new FileDataStore();

        // MySQL-based (çalışması için DB bağlantısı doğru olmalı!)
         DataStore ds = new MySQLDataStore();

        ds.put("isim", "Burak", 5);  // 5 saniye sonra geçersiz olacak
        printValue(ds, "isim");

        try {
            Thread.sleep(6000); // 6 saniye bekle
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        printValue(ds, "isim");
    }
}
