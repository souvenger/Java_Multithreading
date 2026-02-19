import java.util.*;

public class collectionEx {
    public static void main(String[] args) {
        //List<object -- default> we can set
        List<String> list = new ArrayList<String>();
        list.add("a");
        list.add("b");
        list.add("c");

        list.remove(2);
        System.out.println(list);
        System.out.println(list.get(0));
        System.out.println(list.size());

        //Using iterator
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        //for loop
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        for (String obj:list) {
            System.out.println(obj);
        }

        //SET
        Set<String> set = new HashSet<String>(); //Set is interface and HashSet is the class that implements it.
        set.add("a");
        set.add("b");

        Set<String> set2 = Set.of("a", "b");

        Set<String> set3 = new TreeSet<>();
        set3.add("a");
        set3.add("b");

        //Map
        Map<String, Set<String>> map = new HashMap<>();
        map.putIfAbsent("a", set);
        map.putIfAbsent("b", set2);
        map.putIfAbsent("c", null);
        System.out.println(map.containsKey(null));
        System.out.println(map.containsKey("a"));
        Iterator itr = map.keySet().iterator();
        while (itr.hasNext()) {
            System.out.println(map.get(itr.next()));
        }

        //Queue
        Queue<String> queue = new LinkedList<>();
        Queue<String> queue2 = new ArrayDeque<>();
        queue.offer("a");
        queue.offer("b");
        queue.add("c");

        System.out.println(queue.peek());
        System.out.println(queue.poll());
    }
}
