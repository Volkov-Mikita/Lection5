package Task4;

import Task3.Person;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Person> persons = new ArrayList<>();
        persons.add(new Person("Alex", 24, "Odessa"));
        persons.add(new Person("Oleg", 10, "Lviv"));
        persons.add(new Person("Maks", 35, "Kiev"));
        persons.add(new Person("Sasha", 34, "Odessa"));
        persons.add(new Person("Anna", 20, "Kiev"));
        persons.add(new Person("Nikita", 18, "Kiev"));

        Map<String, List<Person>> groupByCity = persons
                .stream()
                .collect(Collectors.groupingBy(Person::getCity));

        System.out.println("People grouped by city: ");
        groupByCity.forEach((city, people) -> {
            System.out.println(city + "-" + people);
        });

        System.out.println("\nCities populations: ");
        Map<String, Long> peopleInCity = persons
                .stream()
                .collect(Collectors.groupingBy(Person::getCity, Collectors.counting()));
        peopleInCity.forEach((city, count) -> {
            System.out.println(city + " population: " + count);
        });

        List<String> older25 = persons
                .stream()
                .filter(a -> a.getAge() > 25)
                .map(Person::getName)
                .collect(Collectors.toList());
        System.out.println("\nPeople older 25: ");
        System.out.println(older25);
    }
}
