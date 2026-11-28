import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        Set<String> set = new HashSet<>();
        list.add("F");
        list.add("H");
        list.add("V");
        list.add("A");
        list.add("F");
        list.add("V");
        System.out.println(list);
        boolean b = set.addAll(list);
        System.out.println(set);
    }
}