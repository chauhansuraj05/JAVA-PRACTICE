import java.util.*;

// Step 1: Create Student class
class Student {
    int id;
    String name;
    double percentage;

    // Constructor to initialize student details
    Student(int id, String name, double percentage) {
        this.id = id;
        this.name = name;
        this.percentage = percentage;
    }

    // Method to display student details
    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Percentage: " + percentage);
        System.out.println("-------------------------");
    }

    // Step 2: Method to find the student with highest percentage
    public static Student highestPercentage(ArrayList<Student> students) {
        Student high = null;   // Will store the topper student
        double max = 0.0;      // Will store highest marks

        // Loop through all students
        for (Student student : students) {
            if (student.percentage > max) {  // Compare marks
                max = student.percentage;    // Store highest marks
                high = student;              // Store topper student
            }
        }
        return high;  // Return the topper student
    }
}

public class Main {
    public static void main(String[] args) {
        // Step 3: Create an ArrayList of Student objects
        ArrayList<Student> list = new ArrayList<>();

        // Add at least 5 students
        list.add(new Student(1, "Aman", 72.5));
        list.add(new Student(2, "Riya", 88.0));
        list.add(new Student(3, "Tushar", 34.0));
        list.add(new Student(4, "Neha", 29.5));
        list.add(new Student(5, "Vikram", 91.2));

        // Step 4: Print all students
        System.out.println("All Students:\n");
        for (Student s : list) {
            s.display();
        }

        // Step 5: Find topper using the static method
        Student topper = Student.highestPercentage(list);
        System.out.println("Top Student:");
        topper.display();

        // Step 6: Print failed students (below 35%)
        System.out.println("Failed Students:");
        for (Student s : list) {
            if (s.percentage < 35) {
                s.display();
            }
        }
    }
}
