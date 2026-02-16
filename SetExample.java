
import java.util.*;

public class SetExample {

    public static void main(String[] args) {

        Set<String> set = new HashSet<>();
        set.add("Vaishnavi");
        set.add("ABC");
        set.add("Vaishnavi");  //Duplicates don't allow

        System.out.println(set);
        System.out.println("Class : " + set.getClass());
    }
}
