import java.util.List;
import java.util.stream.Stream;

public class StreamOperation1 {
    List<String> names2 = List.of("Balaji", "Seshadri");
    // Create a stream
    Stream<String> stream = names2.stream();
    // First terminal operation
    long counts = stream.count();   // OK
    // Second terminal operation on the same stream
    long again = stream.count();
}