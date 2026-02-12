package main.java1.com.TE;

import java.util.Arrays;
import java.util.Comparator;

public class CWriteAJavaProgramToFindtheSecondHighestNumberFromAGivenArray {

    public static void main(String[] args) {
        int a[] = {1, 11, 222, 33, 33, 2, 2, 33, 3,
                    44, 4, 4, 5, 677, 8,
                    8, 9, 9, 10, 6};
        Arrays.stream(a).boxed()
        .sorted(Comparator.reverseOrder())
        .skip(1).findFirst()
        .ifPresent(System.out::println);
    }
}