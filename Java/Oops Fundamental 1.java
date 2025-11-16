// Student.java
class Student {
    // Static variable
    static String collegeName;

    // Non-static variables
    int rollNo;
    String name;
    double marks;

    // Static block
    static {
        collegeName = "ABC University";
        System.out.println("Static Block: College name initialized");
    }

    // Non-static block
    {
        System.out.println("Non-Static Block: Student object is created");
    }

    // Constructor 1
    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = 0;   // default
    }

    // Constructor 2
    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    // Constructor 3
    Student(double marks) {
        this.rollNo = 0;
        this.name = "Unknown";
        this.marks = marks;
    }

    // Method Overloading
    void printDetails() {
        System.out.println("Roll No: " + rollNo + ", Name: " + name);
    }

    void printDetails(boolean showMarks) {
        if (showMarks) {
            System.out.println("Roll No: " + rollNo + ", Name: " + name + ", Marks: " + marks);
        } else {
            printDetails();
        }
    }

    // Static Method
    static void showCollege() {
        System.out.println("College Name: " + collegeName);
    }

    // Non-static Method
    void checkPassOrFail() {
        if (marks >= 35) {
            System.out.println(name + " -> Passed");
        } else {
            System.out.println(name + " -> Failed");
        }
    }
}

// Main Class
public class UniversityTest {
    public static void main(String[] args) {
        // Creating objects using different constructors
        Student s1 = new Student(1, "Rahul");
        Student s2 = new Student(2, "Sneha", 80);
        Student s3 = new Student(25.5);

        // Print details
        s1.printDetails();
        s1.printDetails(true);

        s2.printDetails();
        s2.printDetails(true);

        s3.printDetails();
        s3.printDetails(true);

        // Check pass/fail
        s1.checkPassOrFail();
        s2.checkPassOrFail();
        s3.checkPassOrFail();

        // Show college name
        Student.showCollege();
    }
}
