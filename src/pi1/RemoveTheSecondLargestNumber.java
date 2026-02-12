package pi1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

public class RemoveTheSecondLargestNumber {


    public static void main(String[] args) {
        int[] arrayValue = {10,20,30,40,30,40};
        int valueP1 = Arrays.stream(arrayValue).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow(NoSuchElementException::new);
        System.out.println("Second largest number is: " + valueP1);

        int valueP2 = Arrays.stream(arrayValue)
                .boxed() // convert IntStream -> Stream<Integer>
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        System.out.println("Second largest number is: " + valueP2);


        System.out.println("Second largest number is: " + valueP2);
        List<List<String>> flatMap = Arrays.asList(
                Arrays.asList("A","B"),
                Arrays.asList("C","D"),
                Arrays.asList("E","F")
        );
        flatMap.stream().flatMap(List::stream).forEach(e->System.out.print(e+" "));
    }
}