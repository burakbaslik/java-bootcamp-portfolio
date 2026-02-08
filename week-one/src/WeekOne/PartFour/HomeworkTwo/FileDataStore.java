package WeekOne.PartFour.HomeworkTwo;

import java.io.*;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

public class FileDataStore implements DataStore {
    private final String filePath = "datastore.dat";
    private Map<String, DataEntry> map;

    public FileDataStore() {
        map = new HashMap<>();
        loadFromFile();
    }

    @Override
    public synchronized void put(String key, String value) {
        map.put(key, new DataEntry(value, 0));
        saveToFile();
    }

    @Override
    public synchronized void put(String key, String value, int ttl) {
        long expiryTime = Instant.now().toEpochMilli() + ttl * 1000L;
        map.put(key, new DataEntry(value, expiryTime));
        saveToFile();
    }

    @Override
    public synchronized String get(String key) throws Exception {
        DataEntry entry = map.get(key);
        if (entry == null) {
            throw new Exception("Key not found: " + key);
        }
        if (entry.getExpiryTime() != 0 && Instant.now().toEpochMilli() > entry.getExpiryTime()) {
            map.remove(key);
            saveToFile();
            throw new Exception("Key expired: " + key);
        }
        return entry.getValue();
    }

    // Dosyadan verileri okur ve haritayı doldurur
    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        try {
            File f = new File(filePath);
            if (!f.exists()) return;

            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
                Object obj = ois.readObject();
                if (obj instanceof Map) {
                    map = (Map<String, DataEntry>) obj;
                }
            }
        } catch (Exception e) {
            System.err.println("Load failed: " + e.getMessage());
            map = new HashMap<>();
        }
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(map);
        } catch (IOException e) {
            System.err.println("Save failed: " + e.getMessage());
        }
    }
}

