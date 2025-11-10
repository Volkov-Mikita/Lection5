package Task6;

import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<String> courses = List.of("Java", "Python", "C++", "JavaScript", "Kotlin");

        List<String> strStartsJ = courses
                .stream()
                .filter(s -> s.startsWith("J"))
                .toList();

        String added = strStartsJ
                .stream()
                .collect(Collectors.joining(", "));

        System.out.println(added);

        final long counted = strStartsJ
                .stream()
                .map(String::toCharArray)
                .count();

        System.out.println("Total chars at courses: " + counted);
    }
}
