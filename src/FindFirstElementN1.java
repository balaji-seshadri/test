import java.util.*;
public class FindFirstElementN1 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add(null);
        list.add("Amma");
        list.add("Aunty");
        list.add("Appa");
        list.stream().findFirst().ifPresent(System.out::println);
//        Optional<String> firstElement = list.stream().findFirst();
//        System.out.println(firstElement.get());
    }
}