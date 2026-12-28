# CENG 201 — Lab 7: Recursive Algorithms and Sorting Algorithms

**Student Name:** SAFİYE ZEYNEP DEMİRYÜLEK  
**Student ID:** 240440010  
**Date:** 11/30/2026  
**GitHub Username:** zeynepdemiryyy

## Project structure

```text
CENG201_LAB7/
├── README.md
├── .gitignore
├── PART_D_COMPLEXITY.md
├── LAB7_Exercise1/
│   ├── Node.java
│   ├── Queue.java
│   └── ReverseQueueDemo.java
└── LAB7_Exercise2/
    ├── Student.java
    ├── StudentQueue.java
    ├── StudentDoublyList.java
    └── Main.java
```

## Requirements

- Java JDK installed (`javac` and `java` available on the command line).
- Run the commands from the `CENG201_LAB7` project root.

## Exercise 1 — Reverse a queue using two queues and recursion

Compile:

```bash
javac LAB7_Exercise1/*.java
```

Run:

```bash
java -cp LAB7_Exercise1 ReverseQueueDemo
```

Expected output:

```text
Original queue: 10 -> 20 -> 30 -> 40 -> 50
Reversed queue: 50 -> 40 -> 30 -> 20 -> 10
```

The recursive method dequeues before its recursive call and enqueues during stack unwinding. This is what reverses the order.

## Exercise 2 — Student Assignment Management System

Compile:

```bash
javac LAB7_Exercise2/*.java
```

Run:

```bash
java -cp LAB7_Exercise2 Main
```

Expected output:

```text
=== Initial student list ===
24444001 - Ali - 0
24444002 - Ayse - 0
24444003 - Mehmet - 0
24444004 - Zeynep - 0
24444005 - Can - 0

=== Initial waiting queue (FIFO) ===
24444001 - Ali - 0
24444002 - Ayse - 0
24444003 - Mehmet - 0
24444004 - Zeynep - 0
24444005 - Can - 0

=== Grading the first three students ===
Graded: Ali -> 80
Graded: Ayse -> 95
Graded: Mehmet -> 65

=== Remaining waiting queue ===
24444004 - Zeynep - 0
24444005 - Can - 0

=== Search: 24444004 ===
Found: 24444004 - Zeynep - 0

=== Delete: 24444005 ===
Student 24444005 deleted.

=== List after grading and deletion ===
24444001 - Ali - 80
24444002 - Ayse - 95
24444003 - Mehmet - 65
24444004 - Zeynep - 0

=== Selection Sort (grade ascending) ===
24444004 - Zeynep - 0
24444003 - Mehmet - 65
24444001 - Ali - 80
24444002 - Ayse - 95

=== Insertion Sort (grade ascending) ===
24444004 - Zeynep - 0
24444003 - Mehmet - 65
24444001 - Ali - 80
24444002 - Ayse - 95
```

The middle three sample names (`Ayse`, `Mehmet`, `Zeynep`) are illustrative because only the first and last names were specified in the task brief. Replace them if your instructor supplied a required roster. Both sorting algorithms receive the same unsorted student order using two independent list instances.

## Part D

See [PART_D_COMPLEXITY.md](PART_D_COMPLEXITY.md) for the completed complexity table and the best-/worst-case comparison of Selection Sort and Insertion Sort.

## Git and GitHub submission

Run these commands from the project root. The remote URL below assumes the repository is named `CENG201_LAB7`; change the repository name if yours differs.

```bash
git init
git checkout -b lab7-recursion-sorting

git add LAB7_Exercise1 LAB7_Exercise2
git commit -m "feat: implement recursive queue reversal and student sorting"

git add README.md PART_D_COMPLEXITY.md .gitignore
git commit -m "docs: add lab instructions and Part D complexity analysis"

git remote add origin https://github.com/zeynepdemiryyy/CENG201_LAB7.git
git push -u origin lab7-recursion-sorting
```

If `origin` already exists, update it instead of adding it again:

```bash
git remote set-url origin https://github.com/zeynepdemiryyy/CENG201_LAB7.git
```

## Final submission checklist

- [ ] Confirm the student roster and replace illustrative names if needed.
- [ ] Compile and run both exercises using the commands above.
- [ ] Confirm the actual console output matches the expected output.
- [ ] Check that all required `.java`, `.md`, and `.gitignore` files are included.
- [ ] Push the `lab7-recursion-sorting` branch and verify it appears on GitHub.
