class Student {
    static String collegeName;
    
    int rollNo;
    String name;
    double marks;
    
    static {
        collegeName = "ABC University";
        System.out.println("Static Block: College name initialized") ;    }
        {
            System.out.println("Non- Static Block: Student object is created");
        }
        
        
     Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = 0;   
    }
    
   Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }
    
     Student(double marks) {
        this.rollNo = 0;
        this.name = "Unknown";
        this.marks = marks;
    }
    
     void printDetails() {
        System.out.println("Roll No: " + rollNo + ", Name: " + name);
    }

    void printDetails(boolean showMarks) {
        if (showMarks) {
            System.out.println("Roll No: " + rollNo + ", Name: " + name + ", Marks: " + marks);
        } else {
            printDetails( );
        }
    }
    
     static void showCollege() {
        System.out.println("College Name: " + collegeName);
    }
    
        void checkPassOrFail() {
        if (marks >= 35) {
            System.out.println(name + " Passed");
        } else {
            System.out.println(name + " Failed");
        }
    }
}


public class UniversityTest{
	public static void main(String[] args) {
		Student s1 = new Student(1, "Rahul");
        Student s2 = new Student(2, "Sneha", 80);
        Student s3 = new Student(26.0);

        
        s1.printDetails();
        s1.printDetails(true);

        s2.printDetails();
        s2.printDetails(true);

        s3.printDetails();
        s3.printDetails(true);

        s1.checkPassOrFail();
        s2.checkPassOrFail();
        s3.checkPassOrFail();

        Student.showCollege();
		
	}
}