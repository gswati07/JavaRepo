/*Create a Student class with name, rollNo, and marks as attributes.
Write a method to calculate the grade based on the marks and display the grade.
Create multiple instances of the Student class and print their grades.*/

public class Student {
private String name;
private int rollNo;
private double marks;

public Student(String name, int rollNo, Double marks){
    this.marks=marks;
    this.rollNo=rollNo;
    this.name=name;

}
public String calculateGrade() {
    if (marks >= 90) {
        return "A";
    } else if (marks >= 75) {
        return "B";
    } else if (marks >= 60) {
        return "C";
    } else if (marks >= 50) {
        return "D";
    } else {
        return "F";
    }
}
    public void displayGrade() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
        System.out.println("----------------------------");
    }
public static void main(String[] args){
    Student student1 = new Student("Rahul", 101, 92.5);
    Student student2 = new Student("Ayush", 102, 78.3);
    Student student3 = new Student("Kanika", 103, 65.0);
    Student student4 = new Student("Niyara", 104, 45.7);

    // Display grades of each student
    student1.displayGrade();
    student2.displayGrade();
    student3.displayGrade();
    student4.displayGrade();
}
}
