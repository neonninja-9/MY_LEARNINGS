
package collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapFrequencyCounter {
    public static void main(String[] args) {
        String sentence = "java interview java collection interview java";
        String[] words = sentence.split(" ");
        Map<String, Integer> frequencyMap = new HashMap<String, Integer>();

        for (String word : words) {
            if (frequencyMap.containsKey(word)) {
                frequencyMap.put(word, frequencyMap.get(word) + 1);
            } else {
                frequencyMap.put(word, 1);
            }
        }

        System.out.println(frequencyMap);
    }
}
