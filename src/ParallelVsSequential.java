import java.util.List;

public class ParallelVsSequential {
    public static void main(String[] args) {

        List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9,10);

        System.out.println("Sequential Stream:");
        numbers
                .stream()
                .forEach(n -> {System.out.println(Thread.currentThread().getName()+" - "+n);
                });

        System.out.println("\nParallel Stream:");

        numbers
                .parallelStream()
                .forEach( n -> {
                    System.out.println(Thread.currentThread().getName() +" - "+n);
                });


        // for ordered parallel stream we can use the forEachOrdered

        System.out.println("\n Ordered");
        numbers
                .parallelStream()
                .forEachOrdered( n -> {
                    System.out.println(Thread.currentThread().getName() +" - "+n);
                });

    }
}
