// Student Name: SAFİYE ZEYNEP DEMİRYÜLEK
// Student ID: 240440010
// Date: 11/30/2026
// CENG 201 - Lab 7, Exercise 2
// Represents one student and the student's assignment grade.

public class Student {
    private int studentId;
    private String name;
    private int grade;

    public Student(int studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return studentId + " - " + name + " - " + grade;
    }
}
