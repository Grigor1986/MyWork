package collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class TestMap {
    public static void main(String[] args) {
        Map<Integer, String> states = new HashMap<>();
        states.put(1, "Germany");
        states.put(2, "Sweden");
        states.put(3, "Russia");
        states.put(4, "Italy");
        String first = states.get(1);
        System.out.println(first);
        Set<Integer> keys = states.keySet();
        System.out.println("keys: " + keys);
        Collection<String> values = states.values();
        System.out.println("values: " + values);
        states.replace(1, "Poland");
        System.out.println("values: " + values);
        states.remove(2);
        System.out.println("values: " + values);
        for (Map.Entry<Integer, String> item : states.entrySet()) {
            System.out.printf("Key: %d Value: %s \n", item.getKey(), item.getValue());
        }
    }
}
