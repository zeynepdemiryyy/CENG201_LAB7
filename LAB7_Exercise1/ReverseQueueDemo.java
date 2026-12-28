// Student Name: SAFİYE ZEYNEP DEMİRYÜLEK
// Student ID: 240440010
// Date: 11/30/2026
// CENG 201 - Lab 7, Exercise 1
// Reverses queue1 into queue2 by using recursion.

public class ReverseQueueDemo {

    // Removes each item before the recursive call and enqueues it
    // into queue2 while the recursive calls return.
    public static void reverseQueue(Queue queue1, Queue queue2) {
        // Base case: all items have been removed from queue1.
        if (queue1.isEmpty()) {
            return;
        }

        // Recursive case: save the front item and process the rest.
        int value = queue1.dequeue();
        reverseQueue(queue1, queue2);

        // Enqueue during stack unwinding to reverse the original order.
        queue2.enqueue(value);
    }

    public static void main(String[] args) {
        Queue queue1 = new Queue();
        Queue queue2 = new Queue();

        queue1.enqueue(10);
        queue1.enqueue(20);
        queue1.enqueue(30);
        queue1.enqueue(40);
        queue1.enqueue(50);

        System.out.print("Original queue: ");
        queue1.display();

        reverseQueue(queue1, queue2);

        System.out.print("Reversed queue: ");
        queue2.display();
    }
}
