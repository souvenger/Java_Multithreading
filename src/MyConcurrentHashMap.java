import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class MyConcurrentHashMap<K,V> {

    private int noOfSegments;
    private Segments<K,V>[] segments;

    MyConcurrentHashMap(int noOfSegments) {
        this.noOfSegments = noOfSegments;
        this.segments = new Segments[noOfSegments];
    }

    private int hash(K key) {
        return key.hashCode() % noOfSegments;
    }

    public V put(K key, V value) {
        int segment = hash(key);
        segments[segment].put(key, value);
        return value;
    }

    public V get(K key) {
        int segment = hash(key);
        return segments[segment].get(key);
    }

    private static class Segments<K,V>{

        private ReentrantLock lock = new ReentrantLock();
        private HashMap<K,V> map = new HashMap<>();

        private V put(K key,V value){
            lock.lock();
            try {
                // but need lock for write ops
                map.put(key,value);
            }
            finally {
                lock.unlock();
            }
            return value;
        }
        private V get(K key){
            //can do as many read ops
            return map.get(key);
        }
    }
}
