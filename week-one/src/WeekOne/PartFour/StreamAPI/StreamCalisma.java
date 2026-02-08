package WeekOne.PartFour.StreamAPI;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamCalisma {
    public static void main(String[] args) {
        List<Integer> intList = List.of(1,2,3,4,5,6);
        Stream<Integer> intStream = intList.stream();
        Stream<Integer> squaredStream = intStream.map((x)->x * x);
        Stream<Integer> filteredStream = squaredStream.filter((x) -> x % 3 == 0);

        List<Integer> result = filteredStream.collect(Collectors.toList());
        result.forEach(System.out::println);

    }
}
