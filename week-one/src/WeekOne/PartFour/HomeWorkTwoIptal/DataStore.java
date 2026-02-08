package WeekOne.PartFour.HomeWorkTwoIptal;

public interface DataStore {
    void put(String key, String value);
    void put(String key, String value, int ttlInSeconds);  // Bonus: TTL desteği
    String get(String key);
}
