import java.util.HashMap;
import java.util.Map;

public class hashMap {

    public static void main(String[] args) {
        
        Map<String, Integer> numbers = new HashMap<>();

        numbers.put("one",1);
        numbers.put("two", 2);

    numbers.put("three", 3);


    numbers.putIfAbsent("two", 2);

    System.out.println(numbers);

    System.out.println(numbers.containsValue(2));

    System.out.println(numbers.isEmpty());
    }
    
}
