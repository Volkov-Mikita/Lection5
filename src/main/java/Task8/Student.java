package Task8;

public class Student {
    private String name;
    private int age;
    private double averagemark;
    private String group;

    public Student(String name, int age, double averagemark, String group) {
        this.name = name;
        this.age = age;
        this.averagemark = averagemark;
        this.group = group;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getAveragemark() {
        return averagemark;
    }

    public String getGroup() {
        return group;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", averagemark=" + averagemark +
                ", group='" + group + '\'' +
                '}';
    }
}
