// Student Name: SAFİYE ZEYNEP DEMİRYÜLEK
// Student ID: 240440010
// Date: 30/11/2026
// CENG 201 - Lab 7, Exercise 2
// Doubly linked list of students. Sorting is by grade in ascending order.

public class StudentDoublyList {
    private static class Node {
        Student data;
        Node prev;
        Node next;

        Node(Student data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;

    public StudentDoublyList() {
        head = null;
        tail = null;
    }

    // Inserts a student after the current tail.
    public void insertEnd(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }

        Node newNode = new Node(student);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Returns the matching student, or null if the ID is not present.
    public Student search(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.getStudentId() == studentId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // Updates the grade of the student with the given ID.
    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);
        if (student == null) {
            return false;
        }

        student.setGrade(newGrade);
        return true;
    }

    // Deletes the first node with the given student ID.
    // The head, tail, middle, and single-node cases are handled.
    public boolean delete(int studentId) {
        Node current = head;

        while (current != null && current.data.getStudentId() != studentId) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        if (current.prev != null) {
            current.prev.next = current.next;
        } else {
            head = current.next;
        }

        if (current.next != null) {
            current.next.prev = current.prev;
        } else {
            tail = current.prev;
        }

        // Ensure both endpoints are null after deleting the only node.
        if (head == null) {
            tail = null;
        }
        return true;
    }

    // Displays the list from head to tail.
    public void displayForward() {
        if (head == null) {
            System.out.println("(empty)");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // Iterative selection sort by grade (ascending).
    // Each pass selects the smallest remaining grade and swaps Student references.
    public void selectionSort() {
        for (Node current = head; current != null; current = current.next) {
            Node minNode = current;

            for (Node scan = current.next; scan != null; scan = scan.next) {
                if (scan.data.getGrade() < minNode.data.getGrade()) {
                    minNode = scan;
                }
            }

            if (minNode != current) {
                Student temp = current.data;
                current.data = minNode.data;
                minNode.data = temp;
            }
        }
    }

    // Iterative insertion sort by grade (ascending).
    // Student references are shifted forward; links themselves remain unchanged.
    public void insertionSort() {
        if (head == null || head.next == null) {
            return;
        }

        Node current = head.next;
        while (current != null) {
            Student key = current.data;
            Node scan = current.prev;

            // Strict '>' preserves the relative order of equal-grade students.
            while (scan != null && scan.data.getGrade() > key.getGrade()) {
                scan.next.data = scan.data;
                scan = scan.prev;
            }

            if (scan == null) {
                head.data = key;
            } else {
                scan.next.data = key;
            }

            current = current.next;
        }
    }
}
