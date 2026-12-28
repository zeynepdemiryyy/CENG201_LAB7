// Student Name: SAFİYE ZEYNEP DEMİRYÜLEK
// Student ID: 240440010
// Date: 11/30/2026
// CENG 201 - Lab 7, Exercise 2
// Demonstrates student registration, grading, searching, deletion, and sorting.

public class Main {
    public static void main(String[] args) {
        Student ali = new Student(24444001, "Ali", 0);
        Student ayse = new Student(24444002, "Ayse", 0);
        Student mehmet = new Student(24444003, "Mehmet", 0);
        Student zeynep = new Student(24444004, "Zeynep", 0);
        Student can = new Student(24444005, "Can", 0);

        StudentDoublyList studentList = new StudentDoublyList();
        StudentQueue waitingQueue = new StudentQueue();

        // Add all five students to the assignment list and waiting queue.
        studentList.insertEnd(ali);
        studentList.insertEnd(ayse);
        studentList.insertEnd(mehmet);
        studentList.insertEnd(zeynep);
        studentList.insertEnd(can);

        waitingQueue.enqueue(ali);
        waitingQueue.enqueue(ayse);
        waitingQueue.enqueue(mehmet);
        waitingQueue.enqueue(zeynep);
        waitingQueue.enqueue(can);

        System.out.println("=== Initial student list ===");
        studentList.displayForward();

        System.out.println("\n=== Initial waiting queue (FIFO) ===");
        waitingQueue.display();

        // Grade the first three students in FIFO order.
        System.out.println("\n=== Grading the first three students ===");
        int[] grades = {80, 95, 65};
        for (int i = 0; i < grades.length && !waitingQueue.isEmpty(); i++) {
            Student nextStudent = waitingQueue.dequeue();
            studentList.updateGrade(nextStudent.getStudentId(), grades[i]);
            System.out.println("Graded: " + nextStudent.getName()
                    + " -> " + grades[i]);
        }

        System.out.println("\n=== Remaining waiting queue ===");
        waitingQueue.display();

        // Search for student 24444004.
        System.out.println("\n=== Search: 24444004 ===");
        Student found = studentList.search(24444004);
        System.out.println(found != null ? "Found: " + found : "Student not found.");

        // Delete student 24444005 (Can).
        System.out.println("\n=== Delete: 24444005 ===");
        System.out.println(studentList.delete(24444005)
                ? "Student 24444005 deleted."
                : "Student 24444005 not found.");

        System.out.println("\n=== List after grading and deletion ===");
        studentList.displayForward();

        // Make an independent copy in the same unsorted order so that both
        // sorting algorithms are demonstrated on equivalent input data.
        StudentDoublyList insertionSortList = new StudentDoublyList();
        insertionSortList.insertEnd(studentList.search(24444001));
        insertionSortList.insertEnd(studentList.search(24444002));
        insertionSortList.insertEnd(studentList.search(24444003));
        insertionSortList.insertEnd(studentList.search(24444004));

        // Demonstrate selection sort on the original list.
        System.out.println("\n=== Selection Sort (grade ascending) ===");
        studentList.selectionSort();
        studentList.displayForward();

        // Demonstrate insertion sort on the independent, unsorted copy.
        System.out.println("\n=== Insertion Sort (grade ascending) ===");
        insertionSortList.insertionSort();
        insertionSortList.displayForward();
    }
}
