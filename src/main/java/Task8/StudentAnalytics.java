package Task8;

import java.util.*;
import java.util.stream.Collectors;

public class StudentAnalytics {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Nikita", 18, 90, "KND-22"));
        students.add((new Student("Maks", 20, 84, "KND-22")));
        students.add((new Student("Sasha", 25, 95, "KND-21")));
        students.add((new Student("Oleg", 17, 80, "KND-21")));
        students.add((new Student("Anna", 21, 99, "KND-22")));

        double averageMarkOfStudents = students
                .stream()
                .mapToDouble(Student::getAveragemark)
                .average()
                .orElse(0.0);

        System.out.println("Average marks of students: " + averageMarkOfStudents);

        List<Student> tir3 = students
                .stream()
                .sorted(Comparator.comparingDouble(Student::getAveragemark).reversed())
                .limit(3)
                .toList();
        System.out.println("Top 3 students: " + tir3);



    }
}
