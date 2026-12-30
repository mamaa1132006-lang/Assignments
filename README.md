# تكاليف هياكل بيانات — Data Structure Assignments

**Mohammed**

Solutions for the Data Structure course assignments, written in Java.
Each question is marked with a comment in the code, and every file has
a `main` method with a small demo so the code can be run and checked.

## Contents

### Assignment 1 (`assignment_1`)

Topics: Introduction to DS, Arrays, Singly Linked List, Circular Linked List, Doubly Linked List.

| File | Questions |
| --- | --- |
| `ArrayQuestions.java` | Q1 clone an array, Q2 remove a random element, Q3 remove a specific element, Q4 reverse an array |
| `SinglyLinkedList.java` | Q5 concatenate two lists, Q6 rotate right by k, Q7 search (position), Q8 index of a value, Q9 remove at a position |
| `DoublyLinkedList.java` | Q10 remove duplicates, Q11 traverse in reverse, Q12 search |
| `CircularLinkedList.java` | Q13 insert at a position, Q14 delete at a position, Q15 search, Q16 split into two halves |
| `Theoretical_Answers.md` | Singly vs Circular vs Doubly Linked List: uses, pros, and cons |

### Assignment 2 (`assignment_2`)

Topics: Stack, Queue, Big O, Binary Tree, Graphs.

| File | Questions |
| --- | --- |
| `StackQueueQuestions.java` | Q1 reverse a string using a stack, Q2 sort a stack using another stack, Q3 reverse a queue, Q4 priority queue (smallest first), Q5 merge two sorted queues |
| `Theoretical_Answers.md` | Adjacency List vs Adjacency Matrix representation of a graph |

## How to run

From the root of this repository:

```bash
javac assignment_1/*.java assignment_2/*.java
java assignment_1.ArrayQuestions
java assignment_1.SinglyLinkedList
java assignment_1.DoublyLinkedList
java assignment_1.CircularLinkedList
java assignment_2.StackQueueQuestions
```

## Notes on conventions

- Q7 returns a **1-based position** (first node = 1), while Q8 returns a
  **0-based index** (first node = 0) and `-1` when the value is not found.
- Insert/delete positions in the linked lists are **0-based indexes**
  (0 = first node).
- In Q16, when the list size is odd, the first half gets the extra element.
- In Q2 of Assignment 2, the sorted stack has the smallest element on top.
