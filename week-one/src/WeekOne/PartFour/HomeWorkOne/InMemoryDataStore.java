package WeekOne.PartFour.HomeWorkOne;

import java.util.HashMap;
import java.util.Map;

public class InMemoryDataStore implements DataStore {

    private Map<String, String> store;

    public InMemoryDataStore() {
        store = new HashMap<>();
    }

    @Override
    public void put(String key, String value) {
        store.put(key, value);
    }

    @Override
    public String get(String key) {
        return store.get(key);
    }

}
