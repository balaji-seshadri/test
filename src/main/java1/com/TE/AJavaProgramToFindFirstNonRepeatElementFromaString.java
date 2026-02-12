package main.java1.com.TE;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class AJavaProgramToFindFirstNonRepeatElementFromaString {
    public static void main(String[] args) {
        String input="hi welecome to india";
        String uniqueElements = Arrays.stream(input.split("")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().
                filter(e->e.getValue()>1)
                .findFirst()
                .map(Map.Entry::getKey)
                .get();
        System.out.println(uniqueElements);
    }
}
