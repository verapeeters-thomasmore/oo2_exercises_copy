package be.thomasmore.oo2.week1_OPL.generics.exercise2;

import javax.management.openmbean.TabularData;
import java.util.HashMap;
import java.util.Map;

public class DataCache<K, V> {
    private Map<K, V> cache = new HashMap<>();

    public void cacheData(K key, V value) {
        cache.put(key, value);
     }

    public V retrieveData(K key1) {
        return cache.get(key1);
    }

    public boolean isCached(K key) {
        return cache.containsKey(key);
    }

    public void clearCache() {
        cache.clear();
    }
}
