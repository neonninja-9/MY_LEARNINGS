import java.util.*;

public class ArrayListDemo {
    @SuppressWarnings("unlikely-arg-type")
    public static void main(String[] args) {
        //------Create------
        //ways to create a arrayList
        //a) use List referance
        List<String> list1 = new ArrayList<>();
        //b) use ArrayList referance
        ArrayList<String> topics = new ArrayList<String>();
        //c)ListOf method




        //-----ADD------
        //add elements to ArrayList
        topics.add("Arrays");
        topics.add("Strings");
        topics.add("Collections");

        //add at a perticular place
        topics.add(1, "OOP");

        //----remove------
        //remove an element
        topics.remove("Strings");//remove takes an object
        topics.remove(1);//it will remove 1 index value not 1
        topics.remove(Integer.valueOf(1));//now it will remove 1
        topics.removeAll(topics);

        //------Array to ArrayList-----
        Integer[] numbersArray = {1, 2, 3, 4};
        List<Integer> numbers = new ArrayList<Integer>(Arrays.asList(numbersArray));
        numbers.add(5);
        System.out.println("Array to ArrayList: " + numbers);

        //-----ArrayList to Array------
        Integer[] copiedNumbers = numbers.toArray(new Integer[0]);
        System.out.println("ArrayList to Array: " + Arrays.toString(copiedNumbers));

        // Iterate using for-each loop.
        System.out.println("Using for-each loop:");
        for (String topic : topics) {
            System.out.println(topic);
        }

        // Iterate using Iterator.
        System.out.println("Using Iterator:");
        Iterator<String> iterator = topics.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Sort ArrayList.
        Collections.sort(topics);
        System.out.println("After sorting: " + topics);

        // Clear all elements.
        topics.clear();
        System.out.println("After clear: " + topics);
        System.out.println("Is empty? " + topics.isEmpty());






        System.out.println(topics);
    }
}
