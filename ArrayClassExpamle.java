import java.util.Arrays;

public class ArrayClassExpamle {
    public static void main(String[] args) {
        Integer[] numbers = {12, 34, 56, 78, 4};
        Arrays.sort(numbers);

        Arrays.fill(numbers, 56);

        for(int i : numbers){
            System.out.println(i + "");
        }
    }
    
}
