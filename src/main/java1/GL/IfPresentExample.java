package main.java1.GL;

import java.util.Optional;

public class IfPresentExample {
    public static void main(String[] args) {
        // Create an Optional with a value
//        Optional<String> name1 = Optional.of("Balaji");
//
//        // Runs only if value is present
//        name1.ifPresent(n -> System.out.println("Hello... " + n));
//
//        // Create an empty Optional
//        Optional<String> emptyName2 = Optional.empty();
//
//        // Nothing will be printed because it's empty
//        emptyName2.ifPresent(n -> System.out.println("Hello, " + n));

        Optional<String> optName = Optional.ofNullable(null);
        // Handle safely with ifPresentOrElse
        optName.ifPresent(
                n -> System.out.println("============ ")
        );


        //Throws error
//        Optional<String> emptyName3 = Optional.of(null);
//        // Nothing will be printed because it's empty
//        emptyName3.ifPresent(n -> System.out.println("Hello+++ " + n));
    }
}