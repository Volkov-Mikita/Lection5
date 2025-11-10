package Task2;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        System.out.println("Even numbers: ");
        numbers
                .stream()
                .filter(n -> n % 2 == 0)
                .forEach(n -> System.out.println(n + " "));

        System.out.println("\nn*n: ");
        numbers
                .stream()
                .map(n -> n * n)
                .forEach(n -> System.out.println(n + ""));

        System.out.println("\nSum of n*n: ");

        final int sum = numbers
                .stream()
                .map(n -> n * n)
                .reduce(0, Integer::sum);
        System.out.println(sum);


        System.out.println("-----------With for ---------------");
        System.out.println("\nEven numbers: ");
        for (int i = 0; i < numbers.size(); i++){
            if (numbers.get(i) % 2 == 0){
                System.out.println(numbers.get(i));
            }
        }
        System.out.println("\nn*n: ");
        for (Integer n : numbers){
            System.out.println(n * n);
        }
        System.out.println("\nSum of n*n: ");
        int sum1 = 0;
        for (Integer n: numbers){
            sum1 += n*n;
        }
        System.out.println(sum1);
    }
}
