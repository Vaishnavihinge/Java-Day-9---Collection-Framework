
import java.util.TreeSet;

public class TreeSetExample {

    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();
        set.add(50);
        set.add(10);
        set.add(20);
        set.add(60);
        set.add(20);   //Duplicate ignored

        System.out.println(set);
    }
}
//Output is in Ascending Order
