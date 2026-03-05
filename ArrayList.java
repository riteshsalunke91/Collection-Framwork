import java.util.List;

public class ArrayList {

    public static void main(String[] args) {
        List<Integer> list = new java.util. ArrayList();
        // list.add(1);
        // list.add(2);
        // list.add(3);
        // System.out.println(list);

        // list.add(4);
        // System.out.println(list);

        // list.add(1,50);
        // System.out.println(list);


        // List<Integer> newList = new java.util.ArrayList<>();
        // newList.add(150);
        // newList.add(160);

        // list.addAll(newList);
        // System.out.println(list);


        // System.out.println(list.get(1));




        //remove

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        list.add(70);
        list.add(80);
        list.add(90);

        System.out.println(list);

        // list.remove(1);
        // System.out.println(list);

        // list.remove(Integer.valueOf(30));//elemet remove
        // System.out.println(list);

        // list.clear();  ///remove all element 
        // System.out.println(list);

        list.set(2, 1000);  //change element 
        System.out.println(list);

        System.out.println(list.contains(50));

        
    }
}