
import java.util.ArrayList;

public class ArrayListExample {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("Mango");
        list.add("Banana");
        list.add("Apple");
        list.add("Mango");   //Allows duplicate
        System.out.println("Array list ; " + list);

        System.out.println("Index : " + list.get(2));

        list.set(1, "Pineapple");  //Update
        System.out.println("Array List : " + list);

        list.remove(3);
        System.out.println("After removing index 3: " + list);

    }
}
