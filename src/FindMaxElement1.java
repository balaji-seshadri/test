import java.util.*;

public class FindMaxElement1 {
    public static void main(String args[]) {
        List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
        int maxs =  myList.stream()
                .max(Integer::compare)
                .get();
        System.out.println(maxs);

        /* or we can try using below way */
        /* When numbers are given as Array
        */
        int[] arr = {10,15,8,49,25,98,98,32,15};

        int maxdata1 = Arrays.stream(arr).boxed()
                .max(Comparator.naturalOrder()).get();
        System.out.println(maxdata1);

        List<String> names = new ArrayList<>();
        names.add("Balaji");
        names.add("Seshadri");
        Collections.sort(names); // modifies the list


    }
}