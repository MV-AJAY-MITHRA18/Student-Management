import java.util.*;

class Student {
    String name;
    Student(String name) {
        this.name = name;
    }
}

public class Main {
    static ArrayList<Student> list = new ArrayList<>();

    public static void main(String[] args) {
        list.add(new Student("Ajay"));
        list.add(new Student("Rahul"));

        for (Student s : list) {
            System.out.println(s.name);
        }
    }
}