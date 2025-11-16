import java.util.*;

class Student {
    int id;
    String name;
    double percentage;

    Student(int id, String name, double percentage) {
        this.id = id;
        this.name = name;
        this.percentage = percentage;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(1, "Aman", 72.5));
        list.add(new Student(2, "Riya", 88.0));
        list.add(new Student(3, "Tushar", 34.0));
        list.add(new Student(4, "Neha", 29.5));
        list.add(new Student(5, "Vikram", 91.2));

        // Print all students
        System.out.println("All Students:");
        for (Student s : list) {
            System.out.println(s.id + " " + s.name + " " + s.percentage);
        }

        // Find top student
        Student top = list.get(0);
        for (Student s : list) {
            if (s.percentage > top.percentage) {
                top = s;
            }
        }
        System.out.println("\nTop Student: " + top.name + " " + top.percentage);

        // Print failed students
        System.out.println("\nFailed Students:");
        for (Student s : list) {
            if (s.percentage < 35) {
                System.out.println(s.name + " " + s.percentage);
            }
        }
    }
}
