package main.java1.com.TE;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class AFindAllDuplicateElementFromaGivenString {

    public static void main(String[] args) {

        String input = "ilovejavatechie";
        List<String> str = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(),
                Collectors.counting())).entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(e -> e.getKey())
                .collect(Collectors.toList());

        System.out.println(str);

    }
}
