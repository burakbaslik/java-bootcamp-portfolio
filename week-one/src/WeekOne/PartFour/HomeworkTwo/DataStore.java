package WeekOne.PartFour.HomeworkTwo;

public interface DataStore {
    void put(String key, String value);
    void put(String key, String value, int ttl);
    String get(String key) throws Exception;
}
