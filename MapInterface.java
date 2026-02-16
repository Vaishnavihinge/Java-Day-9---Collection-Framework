
import java.util.HashMap;
import java.util.Map;

public class MapInterface {

    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();  //Create Map Object
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "Sql");

        map.put(1, "C++");
        System.out.println(map);

        System.out.println(map.get(1));

        map.remove(1);
        System.out.println(map);
    }
}
