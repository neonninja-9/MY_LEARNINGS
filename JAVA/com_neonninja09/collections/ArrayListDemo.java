
package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> topics = new ArrayList<String>();
        topics.add("Arrays");
        topics.add("Strings");
        topics.add("Collections");
        topics.add(1, "OOP");
        topics.remove("Strings");
        Collections.sort(topics);

        System.out.println(topics);
        Iterator<String> iterator = topics.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
