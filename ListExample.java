
import java.util.*;

public class ListExample {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(10);
        list.add(20);  //Duplicate allow in List
        list.add(1, 50);
        System.out.println(list);
        System.out.println("Element at index 1 : " + list.get(2));
        System.out.println("First Integer : " + list.getFirst());
        System.out.println("Last Integer : " + list.getLast());
    }
}
