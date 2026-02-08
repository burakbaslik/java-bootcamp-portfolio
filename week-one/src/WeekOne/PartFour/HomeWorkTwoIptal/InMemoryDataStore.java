package WeekOne.PartFour.HomeWorkTwoIptal;

import java.util.HashMap;
import java.util.Map;

public class InMemoryDataStore implements DataStore {

    private static class ValueWithExpiry {
        String value;
        long expiryTime; // millis

        ValueWithExpiry(String value, int ttlInSeconds) {
            this.value = value;
            this.expiryTime = ttlInSeconds > 0 ?
                    System.currentTimeMillis() + ttlInSeconds * 1000L : Long.MAX_VALUE;
        }
    }

    private final Map<String, ValueWithExpiry> data = new HashMap<>();

    @Override
    public void put(String key, String value) {
        put(key, value, 0); // TTL yoksa sonsuz yaşar
    }

    @Override
    public void put(String key, String value, int ttlInSeconds) {
        data.put(key, new ValueWithExpiry(value, ttlInSeconds));
    }

    @Override
    public String get(String key) {
        ValueWithExpiry entry = data.get(key);
        if (entry == null) return null;
        if (System.currentTimeMillis() > entry.expiryTime) {
            data.remove(key);
            throw new RuntimeException("Veri süresi dolmuş: " + key);
        }
        return entry.value;
    }
}
