package Task1;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalDemo {

    public static void main(String[] args) {
        Predicate<String> startWithUpperCase = s -> !s.isEmpty() && Character.isUpperCase(s.charAt(0));
        System.out.println("Starts with uppercase (Hello): " + startWithUpperCase.test("Hello"));
        System.out.println("Starts with uppercase (hello): " + startWithUpperCase.test("hello"));

        Function<String, Integer> stringLenght = String::length;
        System.out.println("\nLenght of word Hello: " + stringLenght.apply("Hello"));

        Supplier<Double> randomNumber = Math::random;
        System.out.println("\nRandom number from 0 to 1: " + randomNumber.get());

        Consumer<String> strWithUpperCase = s -> System.out.println(s.toUpperCase());

        strWithUpperCase.accept("\nString WITH upper case");
    }

}
