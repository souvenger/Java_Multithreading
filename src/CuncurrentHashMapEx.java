import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

public class CuncurrentHashMapEx {
    public static void main(String[] args) {
        ConcurrentHashMap<String,String> map = new ConcurrentHashMap<>();
        map.put("key1", "value1");
        map.put("key2", "value2");
        System.out.println(map.get("key1"));
        map.remove("key1");

        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            String key = it.next();
            System.out.println(key + ": " + map.get(key));
        }

        //slipped conditions :- if more than 2 threads check the if and enters into the map.put then the 2nd thread will
        //overwrite the value of the first

        /*
        While ConcurrentHashMap is thread-safe and guarantees that individual methods like get() or put() are atomic,
        it does not automatically make compound operations (check-then-act) atomic.
        Fails Check then act conditions
         */

        //compound ops is not atomic
        if(!map.containsKey("key1")){
            map.put("key1","value1");
        }

        //it provides atomic compound ops like putifabsenr and computeifabsent
        map.putIfAbsent("key1","value1");
        map.computeIfAbsent("key1",(k)->{System.out.println("key1: "+k);return "value1";});



    }
}
