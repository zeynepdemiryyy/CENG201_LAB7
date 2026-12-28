# Part D — Complexity Analysis

**Student Name:** SAFİYE ZEYNEP DEMİRYÜLEK  
**Student ID:** 240440010  
**Date:** 11/30/2026

## Complexity table

Let `n` be the number of elements in the relevant data structure.

| Operation / Algorithm | Best case | Average case | Worst case | Extra space | Explanation |
|---|---:|---:|---:|---:|---|
| Queue `enqueue` (linked list with `rear`) | O(1) | O(1) | O(1) | O(1) | Attach one new node at the rear. |
| Queue `dequeue` | O(1) | O(1) | O(1) | O(1) | Remove the front node and update `rear` if the queue becomes empty. |
| Queue `isEmpty` | O(1) | O(1) | O(1) | O(1) | Check whether `front == null`. |
| Queue `display` | O(n) | O(n) | O(n) | O(1) | Visit each node once. |
| Recursive queue reversal | O(n) | O(n) | O(n) | O(n) | Each item is dequeued/enqueued once; recursion depth reaches `n`. |
| Doubly-list `insertEnd` (with `tail`) | O(1) | O(1) | O(1) | O(1) | Append using the tail pointer. |
| Doubly-list `search` | O(1) | O(n) | O(n) | O(1) | The target may be at the head or may require a full traversal. |
| Doubly-list `updateGrade` | O(1) | O(n) | O(n) | O(1) | Search dominates the operation. |
| Doubly-list `delete` by ID | O(1) | O(n) | O(n) | O(1) | Finding the node dominates; unlinking a found node is O(1). |
| Doubly-list `displayForward` | O(n) | O(n) | O(n) | O(1) | Visit all nodes. |
| Selection sort | O(n²) | O(n²) | O(n²) | O(1) | It scans the unsorted suffix on every pass, regardless of initial order. |
| Insertion sort | O(n) | O(n²) | O(n²) | O(1) | Already sorted input needs one comparison per later element; reverse order causes maximum shifts. |

## Selection Sort vs. Insertion Sort

**Selection Sort**
- Repeatedly finds the minimum grade in the unsorted part and places it at the next position.
- Performs approximately `n(n - 1) / 2` comparisons in best, average, and worst cases, so all three time complexities are **O(n²)**.
- Performs at most `n - 1` swaps in this implementation.
- Its running time does not improve meaningfully when the input is already sorted.

**Insertion Sort**
- Takes each next element and inserts it into the correct position in the already-sorted prefix.
- Best case: **O(n)** when the list is already sorted, because each element is checked once and no shifts are needed.
- Average and worst cases: **O(n²)**. In reverse-sorted order, each new element may need to move across the entire sorted prefix.
- It is adaptive and stable in this implementation: equal grades are not moved past one another because the comparison uses strict `>`.

## Exercise 1 — Recursive queue reversal

`reverseQueue` performs one dequeue for each of the `n` values and one enqueue for each value while recursion unwinds. Therefore, its time complexity is **O(n)**. The maximum recursive depth is `n`, so the call-stack space is **O(n)**. The second queue also stores `n` values, so total auxiliary storage, including that queue, is O(n).

The enqueue operation must happen **after** the recursive call. If `queue2.enqueue(value)` is executed before the recursive call, values are appended in their original dequeue order (`10, 20, 30, 40, 50`), so the second queue is not reversed.

## Notes about the implementation

- Both queue implementations reset `rear` to `null` when the final item is dequeued.
- The doubly linked list updates both neighboring links and its `head`/`tail` references when deleting a node.
- Both sorting methods sort in ascending grade order and are iterative.
- The sort methods exchange `Student` references stored in nodes; they do not change the node links.
