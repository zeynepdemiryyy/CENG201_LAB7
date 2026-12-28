// Student Name: SAFİYE ZEYNEP DEMİRYÜLEK
// Student ID: 240440010
// Date: 30/11/2026
// CENG 201 - Lab 7, Exercise 2
// FIFO waiting queue for Student objects, implemented with a singly linked list.

public class StudentQueue {
    private static class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;

    public StudentQueue() {
        front = null;
        rear = null;
    }

    // Adds a student to the end of the waiting line.
    public void enqueue(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }

        Node newNode = new Node(student);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Removes and returns the student at the front of the line.
    public Student dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot dequeue from an empty student queue.");
        }

        Student student = front.data;
        front = front.next;

        // If the queue becomes empty, both ends must be null.
        if (front == null) {
            rear = null;
        }

        return student;
    }

    public boolean isEmpty() {
        return front == null;
    }

    // Prints students in FIFO order without changing the queue.
    public void display() {
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }

        Node current = front;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
