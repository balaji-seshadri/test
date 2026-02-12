package main.java1.com.TE;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CJavaProgramToFindAllElementsFromanArrayWhoseValueStartsWith1 {
    public static void main(String[] args) {

        int numbers[] = {1, 11, 222, 33, 33, 2, 2, 33, 3,
                44, 4, 4, 5, 677, 8,
                8, 9, 9, 10, 6};
        List<String> string = Arrays.stream(numbers).boxed()
                .map(s->s+"")
                .filter(s->s.startsWith("2"))
                .collect(Collectors.toList());
        System.out.println(string);
    }
}