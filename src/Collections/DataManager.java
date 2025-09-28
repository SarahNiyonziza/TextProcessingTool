package Collections;

import java.util.*;

public class DataManager {
    private final Map<String, Entry> data = new HashMap<>();

    public void addEntry(String key, String value) {
        data.put(key, new Entry(key, value));
    }

    public void removeEntry(String key) {
        data.remove(key);
    }

    public void updateEntry(String key, String newValue) {
        if (data.containsKey(key)) {
            data.put(key, new Entry(key, newValue));
        }
    }

    public Collection<Entry> getAllEntries() {
        return data.values();
    }
}