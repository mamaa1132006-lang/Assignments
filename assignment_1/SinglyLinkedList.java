package assignment_1;

/**
 * Data Structure - Assignment 1 (Singly Linked List Questions 5-9)
 *
 * Each node stores a value (data) and a reference to the next node.
 * The last node points to null.
 *
 * Position convention used in this file:
 * - searchPosition (Q7) returns a 1-based position (first node = 1).
 * - indexOf (Q8) returns a 0-based index (first node = 0), or -1.
 * - removeAtPosition (Q9) uses a 0-based index (first node = 0).
 */
public class SinglyLinkedList {

    // One node of the list.
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head; // first node, null when the list is empty

    // Adds a value at the end of the list. Used to build test lists.
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Returns the number of nodes in the list.
    public int size() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // Prints the list, for example: 10 -> 20 -> 30 -> null
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // ---------------------------------------------------------------
    // Question 5: Write a function to concatenate two linked lists.
    // The second list is attached after the last node of this list.
    // Time complexity: O(n) to reach the last node of this list.
    // ---------------------------------------------------------------
    public void concatenate(SinglyLinkedList other) {
        if (other == null || other.head == null) {
            return; // nothing to attach
        }
        if (head == null) {
            head = other.head;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = other.head;
    }

    // ---------------------------------------------------------------
    // Question 6: Write a function to rotate a linked list to the
    // right by k places, where k is a non-negative integer.
    // Example: 1 -> 2 -> 3 -> 4 -> 5, k = 2  ==>  4 -> 5 -> 1 -> 2 -> 3
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public void rotateRight(int k) {
        if (head == null || head.next == null || k == 0) {
            return;
        }
        int n = size();
        k = k % n; // rotating by n places gives the same list
        if (k == 0) {
            return;
        }
        // The new tail is at index (n - k - 1), the new head follows it.
        Node newTail = head;
        for (int i = 0; i < n - k - 1; i++) {
            newTail = newTail.next;
        }
        Node newHead = newTail.next;
        newTail.next = null;

        // Attach the old head after the last node of the moved part.
        Node last = newHead;
        while (last.next != null) {
            last = last.next;
        }
        last.next = head;
        head = newHead;
    }

    // ---------------------------------------------------------------
    // Question 7: Write a function to search for an element in a
    // singly linked list and return its position.
    // Position is 1-based: the first node is position 1.
    // Returns -1 if the element is not found.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public int searchPosition(int value) {
        Node current = head;
        int position = 1;
        while (current != null) {
            if (current.data == value) {
                return position;
            }
            current = current.next;
            position++;
        }
        return -1;
    }

    // ---------------------------------------------------------------
    // Question 8: Write a function to find the index of a given data
    // value in a linked list. If the data value is not found in the
    // linked list, return -1.
    // Index is 0-based: the first node is index 0.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public int indexOf(int value) {
        Node current = head;
        int index = 0;
        while (current != null) {
            if (current.data == value) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    // ---------------------------------------------------------------
    // Question 9: Write a function to remove at a specific position
    // from a singly linked list.
    // Position is a 0-based index: 0 removes the first node.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public void removeAtPosition(int position) {
        if (head == null) {
            throw new IndexOutOfBoundsException("The list is empty.");
        }
        if (position < 0 || position >= size()) {
            throw new IndexOutOfBoundsException(
                    "Position " + position + " is out of range.");
        }
        if (position == 0) {
            head = head.next;
            return;
        }
        // Stop at the node before the one we want to remove,
        // then skip over the removed node.
        Node current = head;
        for (int i = 0; i < position - 1; i++) {
            current = current.next;
        }
        current.next = current.next.next;
    }

    public static void main(String[] args) {
        // Question 5
        SinglyLinkedList first = new SinglyLinkedList();
        first.addLast(10);
        first.addLast(20);
        SinglyLinkedList second = new SinglyLinkedList();
        second.addLast(30);
        second.addLast(40);
        first.concatenate(second);
        System.out.print("Q5 Concatenated list: ");
        first.printList();

        // Question 6
        SinglyLinkedList list = new SinglyLinkedList();
        for (int value : new int[]{1, 2, 3, 4, 5}) {
            list.addLast(value);
        }
        list.rotateRight(2);
        System.out.print("Q6 Rotated right by 2: ");
        list.printList();

        // Questions 7 and 8 (list is now 4 -> 5 -> 1 -> 2 -> 3)
        System.out.println("Q7 Position of 1 (1-based): "
                + list.searchPosition(1));
        System.out.println("Q8 Index of 1 (0-based): " + list.indexOf(1));
        System.out.println("Q8 Index of 99 (not found): " + list.indexOf(99));

        // Question 9
        list.removeAtPosition(0);
        System.out.print("Q9 After removing position 0: ");
        list.printList();
    }
}
