package main.java1.streamsGL;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class toArrayMethod {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // Convert to array
        Integer[] array = numbers.stream().toArray(Integer[]::new);
        System.out.println("Array: " + Arrays.toString(array));
        // Convert to primitive array
        for(Integer x: array){
            System.out.print(x+",");
        }
        System.out.println();
          int[] numbersArray = numbers.stream().mapToInt(Integer::intValue).toArray();
        System.out.println("Numbers Array are " + Arrays.toString(numbersArray));
        int[] primitiveArray = numbers.stream().mapToInt(Integer::intValue).toArray();
        System.out.println("Primitive array: " + Arrays.toString(primitiveArray));
        for(int x: primitiveArray){
            System.out.print(x+",");
        }
        Integer[] intArray = new Integer[]{1,266666,3,4,5};
        System.out.println("Integer array: " + Arrays.toString(intArray));
        Stream<Integer> stream1 = Stream.of(intArray);
        //stream1.forEach(s->System.out.print(s+"-"));
        //int valueStream1Is = stream1.max((i1,i2)->i1.compareTo(i2)).get();
        //System.out.println("Value of stream1 is: " + valueStream1Is);
        System.out.println();
        Stream<Integer> stream2 = Stream.of(intArray);
        stream2.forEach(s->System.out.print(s+"#"));
        System.out.println();
        Stream<Integer> stream3 = Stream.of(intArray);
        System.out.println("Stream3: " + stream3.collect(java.util.stream.Collectors.toList()));
        System.out.println();
        Stream<Integer> stream4 = Stream.of(9,19,1692,193,194,195);
        Stream<Integer> s3 = Stream.concat(stream1, stream4);
        s3.max(Integer::compareTo).ifPresent(s->System.out.print(s+"@"));
        //int valueStream4Is = stream4.max(Integer::compareTo).get();
        //System.out.println("Value of stream4 is: " + valueStream4Is);
        //stream4.forEach(s->System.out.print(s+"~"));
        System.out.println();
        Stream<Double> stream5 = Stream.of(19.0,19.1,19.2,19.3,19.4);
        System.out.println("Stream5: " + stream5.collect(java.util.stream.Collectors.toList()));
    }
}