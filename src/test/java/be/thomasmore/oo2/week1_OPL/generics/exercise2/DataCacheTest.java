package be.thomasmore.oo2.week1_OPL.generics.exercise2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DataCacheTest {
    @Test
    public void testCacheWithString() {
        DataCache<String, String> cache = new DataCache<>();
        cache.cacheData("key1", "value1");
        cache.cacheData("key2", "value2");
        cache.cacheData("key3", "value3");

        assertEquals("value1", cache.retrieveData("key1"));
        assertNull(cache.retrieveData("unexisting key"));

        assertTrue(cache.isCached("key2"));
        assertFalse(cache.isCached("unexisting key"));

        cache.clearCache();
        assertFalse(cache.isCached("key1"));
        assertFalse(cache.isCached("key2"));
        assertFalse(cache.isCached("key3"));
    }

    @Test
    public void testCacheWithUserProfile() {
        DataCache<Integer, UserProfile> cache = new DataCache<>();
        cache.cacheData(111, new UserProfile("name1", "email1"));
        cache.cacheData(222, new UserProfile("name2", "email2"));
        cache.cacheData(333, new UserProfile("name3", "email3"));

        UserProfile retrievedData111 = cache.retrieveData(111);
        assertEquals("name1", retrievedData111.getName());
        assertNull(cache.retrieveData(99999));

        assertTrue(cache.isCached(222));
        assertFalse(cache.isCached(99999));

        cache.clearCache();
        assertFalse(cache.isCached(111));
        assertFalse(cache.isCached(222));
        assertFalse(cache.isCached(333));
    }
}
