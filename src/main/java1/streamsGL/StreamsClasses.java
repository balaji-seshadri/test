package main.java1.streamsGL;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsClasses {
    public static void main(String[] args) {
        HashMap<Integer, String> hmap1 = new HashMap<>();
          hmap1.put(100, "A");

        HashMap<Integer, String> hmap2 = new HashMap<>();
          hmap2.put(200, "B");

        Map<Integer, String> map2WithFlatMap = hmap1.entrySet().stream().flatMap(e ->
            java.util.stream.Stream.of(e
                    , new java.util.AbstractMap.SimpleEntry<>(1, "Balaji Seshadri")
                    , new java.util.AbstractMap.SimpleEntry<>(2, "Appa - Seshadri Srinivasan")
                    , new java.util.AbstractMap.SimpleEntry<>(3, "Amma  - Brindha Seshadri")
                    , new java.util.AbstractMap.SimpleEntry<>(4, "KaliAmma - Kovil Aunty")
            )
        ).collect(Collectors.toMap(
            Map.Entry::getKey,
            Map.Entry::getValue,
            (v1, v2) -> v1 + " | " + v2
        ));
        System.out.println("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        map2WithFlatMap.forEach((k, v) -> System.out.println(k + " -> " + v));
        System.out.println(map2WithFlatMap);

        Map<Integer, String> mapWithFlatMap = hmap2.entrySet().stream()
                .flatMap(e -> Stream.of(
                        e,
                        new AbstractMap.SimpleEntry<>(200, "Balaji Seshadri"),
                        new AbstractMap.SimpleEntry<>(200, "Padma Seshadri"),
                        new AbstractMap.SimpleEntry<>(2, "Appa - Seshadri Srinivasan"),
                        new AbstractMap.SimpleEntry<>(3, "Amma - Brindha Seshadri"),
                        new AbstractMap.SimpleEntry<>(4, "KaliAmma - Kovil Aunty")
                ))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                        ,(v1, v2) -> v1 + " | " + v2 // Merging logic
                ));

        System.out.println("BBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBB");
        mapWithFlatMap.forEach((k, v) -> System.out.println(k + ": " + v));
    }
}