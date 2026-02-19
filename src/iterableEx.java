import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

public class iterableEx {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList();
        list.add("a");
        list.add("b");
        Collection<String> collection = list;
        Iterable<String> iterable = collection;
        Iterator iterator = iterable.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());

        }
        for(String it:iterable){
            System.out.println(it);
        }

        iterable.forEach((it)->System.out.println(it));
    }
}
