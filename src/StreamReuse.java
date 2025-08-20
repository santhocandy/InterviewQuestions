import java.util.List;
import java.util.stream.Stream;

public class StreamReuse {
    public static void main(String[] args) {

        // Stream can't be resue once consumed
        Stream<Integer> s = Stream.of(1,12,13,14,15,21,32,43);

//        System.out.println(s.toList());
        s.forEach(out -> System.out.print(out+" "));
//
//        s.forEach(System.out::println);

        System.out.println();
        List<Integer> list = Stream.of(2,7,9,12,17,24,49).toList();
        System.out.println(list);
        list.forEach(out -> System.out.print(out+" "));

    }
}
