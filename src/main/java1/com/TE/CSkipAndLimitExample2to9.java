package main.java1.com.TE;

import java.util.stream.IntStream;

public class CSkipAndLimitExample2to9 {
    public static void main(String[] args) {
        IntStream.rangeClosed(1,10).skip(1).limit(8).forEach(System.out::println);
    }
}
