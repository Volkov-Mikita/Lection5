package Task7;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 10000000; i++){
            numbers.add(i);
        }

        long startTime = System.currentTimeMillis();
        long sumStream = numbers
                .stream()
                .mapToLong(Integer::longValue)
                .sum();
        long endTime = System.currentTimeMillis();
        System.out.println("The sum is: " + sumStream);
        System.out.println("Total time with stream " + (endTime - startTime));


        long startTime2 = System.currentTimeMillis();
        long sumParalelStream = numbers
                .parallelStream()
                .mapToLong((Integer::longValue))
                .sum();
        long endTime2 = System.currentTimeMillis();
        System.out.println("The sum is: " + sumParalelStream);
        System.out.println("Total time with stream " + (endTime2 - startTime2));

    }
}
