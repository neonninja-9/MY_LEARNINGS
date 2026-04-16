package commoninterviewprograms;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterFrequencyDemo {
    public static void main(String[] args) {
        String input = "interview";
        Map<Character, Integer> frequencyMap = new LinkedHashMap<Character, Integer>();

        for (char current : input.toCharArray()) {
            if (frequencyMap.containsKey(current)) {
                frequencyMap.put(current, frequencyMap.get(current) + 1);
            } else {
                frequencyMap.put(current, 1);
            }
        }

        System.out.println(frequencyMap);
    }
}
