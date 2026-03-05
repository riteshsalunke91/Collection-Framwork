import java.util.Stack;

public class satck {
    public static void main(String[] args) {
        Stack<String> animals = new Stack<>();

        animals.push("cat");
        animals.push("dog");
        animals.push("lion");
        animals.push("hors");

        System.out.println("Stack:"+ animals);

        System.out.println(animals.peek());

        animals.pop();

         System.out.println("Stack:"+ animals);

          System.out.println(animals.peek());


    }
    
}
