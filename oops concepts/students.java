import java.util.Scanner;

class Student {

    public String name;          
    private int marks;           
    protected String grade;      
    int rollNumber;              

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
            calculateGrade();
        } else {
            System.out.println("Invalid marks! Must be between 0 and 100.");
        }
    }

    private void calculateGrade() {
        if (marks >= 90)
            grade = "A";
        else if (marks >= 75)
            grade = "B";
        else if (marks >= 50)
            grade = "C";
        else
            grade = "Fail";
    }

    public String getGrade() {
        return grade;
    }

    protected void displayBasicInfo() {
        System.out.println("Name       : " + name);
        System.out.println("Roll Number: " + rollNumber);
    }
}

class Teacher extends Student {

    void showStudentInfo() {
        displayBasicInfo();
        System.out.println("Grade      : " + grade);
    }
}

public class ReportCardSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Teacher student = new Teacher();

        System.out.print("Enter Student Name: ");
        student.name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        student.rollNumber = sc.nextInt();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();
        student.setMarks(marks);

        System.out.println("\n--- Report Card ---");
        student.showStudentInfo();
    }
}