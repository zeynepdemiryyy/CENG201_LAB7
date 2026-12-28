// Student Name: SAFİYE ZEYNEP DEMİRYÜLEK
// Student ID: 240440010
// Date: 30/11/2026
// CENG 201 - Lab 7, Exercise 1
// A queue implemented with a singly linked list.

public class Queue {
    private Node front;
    private Node rear;

    public Queue() {
        front = null;
        rear = null;
    }

    // Adds a value at the rear of the queue.
    public void enqueue(int value) {
        Node newNode = new Node(value);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Removes and returns the value at the front.
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot dequeue from an empty queue.");
        }

        int value = front.data;
        front = front.next;

        // Keep rear consistent when the last node is removed.
        if (front == null) {
            rear = null;
        }

        return value;
    }

    public boolean isEmpty() {
        return front == null;
    }

    // Displays the queue from front to rear.
    public void display() {
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }

        Node current = front;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }
}
