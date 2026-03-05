import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class treemap {
    public static void main(String[] args) {
         Map<String, Integer> numbers = new TreeMap<>();
         numbers.put("One",1);
        numbers.put("Two", 2);
         numbers.put("Three",3);
        numbers.put("Four", 4);
         numbers.put("Five",5);

         numbers.remove("Three");
        

    }
    
}
