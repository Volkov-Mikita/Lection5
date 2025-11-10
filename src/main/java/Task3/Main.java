package Task3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Person> persons = new ArrayList<>();
        persons.add(new Person("Alex", 24, "Odessa"));
        persons.add(new Person("Oleg", 10, "Lviv"));
        persons.add(new Person("Maks", 35, "Kiev"));
        persons.add(new Person("Sasha", 34, "Odessa"));
        persons.add(new Person("Anna", 20, "Kiev"));
        persons.add(new Person("Nikita", 18, "Kiev"));

        List<Person> younger30 = persons
                .stream()
                .filter(a -> a.getAge() < 30)
                .toList();
        System.out.println("People younger 30: ");
        for (Person p: younger30){
            System.out.println(p);
        }

        List<String> namesUpperCase = persons
                .stream()
                .map(s -> s.getName().toUpperCase())
                .toList();

        System.out.println("\nPeople names in Upper case: ");
        System.out.println(namesUpperCase);

        System.out.println("\nPeople in Kiev: ");
        persons
                .stream()
                .filter(s -> s.getCity().equals("Kiev"))
                .forEach(s -> System.out.println(s.getName()));

        final Person olderHuman = persons
                .stream()
                .max(Comparator.comparingInt(Person::getAge))
                .orElse(null);

        System.out.println("\nThe oldest person: " + olderHuman);

    }
}
