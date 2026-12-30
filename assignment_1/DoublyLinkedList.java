package assignment_1;

import java.util.HashSet;

/**
 * Data Structure - Assignment 1 (Doubly Linked List Questions 10-12)
 *
 * Each node stores a value plus two references: next (the following
 * node) and prev (the previous node). This allows traversal in both
 * directions.
 */
public class DoublyLinkedList {

    // One node of the list.
    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head; // first node
    private Node tail; // last node

    // Adds a value at the end of the list. Used to build test lists.
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    // Prints the list from head to tail.
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // ---------------------------------------------------------------
    // Question 10: Write a function to remove duplicate elements
    // from a doubly linked list.
    // The first occurrence of each value is kept; later duplicates
    // are unlinked. A HashSet remembers the values already seen.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public void removeDuplicates() {
        HashSet<Integer> seen = new HashSet<>();
        Node current = head;
        while (current != null) {
            Node nextNode = current.next; // save before possible removal
            if (seen.contains(current.data)) {
                // Unlink the duplicate node from both neighbours.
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
            } else {
                seen.add(current.data);
            }
            current = nextNode;
        }
    }

    // ---------------------------------------------------------------
    // Question 11: Write a function to traverse a doubly linked list
    // in reverse and print all the elements.
    // We start from the tail and follow the prev references.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public void printReverse() {
        Node current = tail;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        }
        System.out.println("null");
    }

    // ---------------------------------------------------------------
    // Question 12: Write a function to search for an element in a
    // doubly linked list.
    // Returns true if the value exists, otherwise false.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public boolean search(int value) {
        Node current = head;
        while (current != null) {
            if (current.data == value) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        for (int value : new int[]{10, 20, 10, 30, 20, 40}) {
            list.addLast(value);
        }
        System.out.print("Original list: ");
        list.printList();

        // Question 10
        list.removeDuplicates();
        System.out.print("Q10 After removing duplicates: ");
        list.printList();

        // Question 11
        System.out.print("Q11 Traversed in reverse: ");
        list.printReverse();

        // Question 12
        System.out.println("Q12 Search for 30: " + list.search(30));
        System.out.println("Q12 Search for 99: " + list.search(99));
    }
}
