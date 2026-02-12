package main.java1.Java8Durga;
import java.util.stream.Stream;

public class StreamOf {
    public static void main(String[] args) {
        Stream<Integer> s1 = Stream.of(1,3,35,5,566,778,99,900,33);
        s1.sorted((i1,i2)->i1.compareTo(i2)).forEach(s-> System.out.print(s+","));
        Double d[] = {2.24,3.44,3.3,44.4,55.5,66.6,99.2,101.1};
        System.out.println();
        Stream<Double> s2 = Stream.of(d);
        s2.sorted((i1,i2)->i1.compareTo(i2)).forEach(s-> System.out.print(s+","));
    }
}