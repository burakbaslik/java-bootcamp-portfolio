package WeekOne.PartFour.HomeWorkTwoIptal;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class FileDataStore implements DataStore {

    private static final String FILE_NAME = "datastore.txt";
    private final Map<String, String> data = new HashMap<>();

    public FileDataStore() {
        loadFromFile();
    }

    @Override
    public void put(String key, String value) {
        data.put(key, value);
        saveToFile();
    }

    @Override
    public void put(String key, String value, int ttlInSeconds) {
        System.out.println("TTL desteklenmiyor (FileDataStore).");
        put(key, value);
    }

    @Override
    public String get(String key) {
        return data.get(key);
    }

    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    data.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("Dosya okunamadı: " + e.getMessage());
        }
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Map.Entry<String, String> entry : data.entrySet()) {
                writer.write(entry.getKey() + "=" + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Dosyaya yazılamadı: " + e.getMessage());
        }
    }
}
