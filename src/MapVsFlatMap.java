import java.util.HashMap;
import java.util.List;
import java.util.stream.Stream;

public class MapVsFlatMap {
    public static void main(String[] args) {
        List<List<Integer>> m = List.of(List.of(1,1),List.of(2,2));

       var map =  m
               .stream()
               .map(List::stream)
               .toList();

        System.out.println(map);

        System.out.println(m.stream().map(i -> i.toString()).toList());


        List<Integer> fmap =  m
                .stream()
                .flatMap(List::stream)
                .toList();

        System.out.println(fmap);
    }
}
