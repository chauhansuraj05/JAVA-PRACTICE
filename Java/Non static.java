class Student {
    // Two non-static members (instance variables)
    String name;
    int age;

    // Method to display details (non-static method)
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Main {
    public static void main(String[] args) {
        // Create an object of Student
        Student s1 = new Student();
        
        // Assign values
        s1.name = "Rahul";
        s1.age = 21;
        
        // Call method
        s1.display();
    }
}
