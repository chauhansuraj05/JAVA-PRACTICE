class Main {

    public static void calculateGrade(String name, int marks) {
        char grade;

        // Decide grade using if/else first, then switch
        if (marks >= 90) {
            grade = 'A';
        } else if (marks >= 70) {
            grade = 'B';
        } else if (marks >= 50) {
            grade = 'C';
        } else {
            grade = 'F';
        }

        // Use switch on grade
        switch (grade) {
            case 'A':
                System.out.println("Student: " + name + ", Grade: A");
                break;
            case 'B':
                System.out.println("Student: " + name + ", Grade: B");
                break;
            case 'C':
                System.out.println("Student: " + name + ", Grade: C");
                break;
            case 'F':
                System.out.println("Student: " + name + ", Grade: F");
                break;
            default:
                System.out.println("Invalid grade");
        }
    }

    public static void main(String[] args) {
        calculateGrade("Ravi", 95);
        calculateGrade("Mangesh", 72);
        calculateGrade("Harsh", 65);
        calculateGrade("Uday", 45);
    }
}
