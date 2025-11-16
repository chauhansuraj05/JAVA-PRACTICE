class Main {

    public static void calculateGrade(String name, int marks) {
        String grade;

        if (marks >= 90) {
            grade = "A";
        } else if (marks >= 70) {
            grade = "B";
        } else if (marks >= 50) {
            grade = "C";
        } else {
            grade = "F";
        }

        System.out.println("Student: " + name + ", Grade: " + grade);
    }

    public static void main(String[] args) {
        calculateGrade("Ravi", 95);
        calculateGrade("Mangesh", 72);
        calculateGrade("Harsh", 65);
        calculateGrade("Uday", 45);
    }
}
