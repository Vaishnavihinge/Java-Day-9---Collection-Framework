
import java.util.LinkedList;

public class LinkedList1 {

    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(30);
        list.add(30);  //Duplicate allow

        System.out.println(list);

        list.addFirst(50);
        list.addLast(100);
        System.out.println(list);

        System.out.println("Index at 1 : " + list.get(1));

        System.out.println("Contains : " + list.contains(100));

        list.remove(0);
        System.out.println(list);

        System.out.println("Size of List : " + list.size());

    }
}
