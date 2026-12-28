package problems4;
import java.util.*;

public class LRUCache {
	class LRUCacheC extends LinkedHashMap<Integer, Integer> {
	    private final int capacity;
	    private final LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();

	    public LRUCacheC(int capacity) {
	        this.capacity = capacity;
	    }

	    public int get(int key) {
	        Integer value = map.remove(key);
	        if (value == null) return -1;
	        map.put(key, value); // move to newest
	        return value;
	    }

	    public void put(int key, int value) {
	        if (map.remove(key) == null && map.size() == capacity) {
	            map.remove(map.keySet().iterator().next()); // oldest
	        }
	        map.put(key, value);
	    }
	}

	/**
	 * Your LRUCache object will be instantiated and called as such:
	 * LRUCache obj = new LRUCache(capacity);
	 * int param_1 = obj.get(key);
	 * obj.put(key,value);
	 */
}
