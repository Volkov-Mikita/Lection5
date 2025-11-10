package Task5;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        List<Integer> values = Arrays.asList(3, 5, 7, 2, 8, 6);

        final int sum = values
                .stream()
                .reduce(0, Integer::sum);
        System.out.println("Sum of all numbers: " + sum);

        final Optional<Integer> max = values
                .stream()
                .reduce(Integer::max);
        System.out.println("\nMax value: " + max);

        final Optional<Integer> min = values
                .stream()
                .reduce(Integer::min);
        System.out.println("Min value: " + min);

        final Optional<Integer> firstBigger4 = values
                .stream()
                .filter(n -> n > 4)
                .findFirst();
        System.out.println("\nFirst number > 4: " + firstBigger4);

        final Optional<Integer> AnyBigger4 = values
                .stream()
                .filter(n -> n > 4)
                .findAny();
        System.out.println("Any number > 4: " + AnyBigger4);
    }
}
