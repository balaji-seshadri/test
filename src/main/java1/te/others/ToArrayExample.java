package main.java1.te.others;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ToArrayExample {

    public static void main(String[] args) {
        /*
        List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry");
        // Convert to Object[]
        Object[] fruitArray = fruits.toArray();
        System.out.println(Arrays.toString(fruitArray));
        // Convert to String[]
        String[] fruitArray2 = fruits.toArray(new String[0]);
        System.out.println(Arrays.toString(fruitArray2));
        */
        List<String> lists = Arrays.asList("amma","appa","balaji","padma","kovilAunty");
        Object arrayValue[] = lists.toArray();
        System.out.println(Arrays.toString(arrayValue));
        List<String> value = (List<String>)lists.stream().sorted().map(s->s+"").filter(s1->s1.endsWith("y")).collect(Collectors.toList());
        System.out.println(value+"aaaaaaaaaaaaaaaaaaaaaaaaa");
    }
}
