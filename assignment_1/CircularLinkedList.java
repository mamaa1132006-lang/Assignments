package assignment_1;

/**
 * Data Structure - Assignment 1 (Circular Linked List Questions 13-16)
 *
 * In a circular linked list the last node points back to the first
 * node instead of null, so there is no end. We keep a reference to
 * the tail; the head is always tail.next.
 *
 * Position convention: positions are 0-based indexes
 * (0 = first node). Insert also allows position == size (append).
 */
public class CircularLinkedList {

    // One node of the list.
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node tail; // last node; tail.next is the head
    private int size;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Adds a value at the end of the list. Used to build test lists.
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (tail == null) {
            tail = newNode;
            tail.next = tail; // a single node points to itself
        } else {
            newNode.next = tail.next;
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // Prints the list once around the circle, back to the head.
    public void printList() {
        if (tail == null) {
            System.out.println("(empty)");
            return;
        }
        Node current = tail.next; // head
        for (int i = 0; i < size; i++) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("(back to " + tail.next.data + ")");
    }

    // Returns the node at a 0-based position.
    private Node nodeAt(int position) {
        Node current = tail.next; // head
        for (int i = 0; i < position; i++) {
            current = current.next;
        }
        return current;
    }

    // ---------------------------------------------------------------
    // Question 13: Write a function to insert a node at a specific
    // position in a circular linked list.
    // Position 0 inserts a new head, position == size appends.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public void insertAtPosition(int position, int data) {
        if (position < 0 || position > size) {
            throw new IndexOutOfBoundsException(
                    "Position " + position + " is out of range.");
        }
        if (position == size) {
            addLast(data);
            return;
        }
        Node newNode = new Node(data);
        if (position == 0) {
            newNode.next = tail.next;
            tail.next = newNode;
        } else {
            Node before = nodeAt(position - 1);
            newNode.next = before.next;
            before.next = newNode;
        }
        size++;
    }

    // ---------------------------------------------------------------
    // Question 14: Write a function to delete a node from a specific
    // position in a circular linked list.
    // Returns the deleted value.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public int deleteAtPosition(int position) {
        if (isEmpty()) {
            throw new IndexOutOfBoundsException("The list is empty.");
        }
        if (position < 0 || position >= size) {
            throw new IndexOutOfBoundsException(
                    "Position " + position + " is out of range.");
        }
        int deletedValue;
        if (size == 1) {
            deletedValue = tail.data;
            tail = null;
        } else if (position == 0) {
            deletedValue = tail.next.data;
            tail.next = tail.next.next; // tail now points to the new head
        } else {
            Node before = nodeAt(position - 1);
            deletedValue = before.next.data;
            before.next = before.next.next;
            if (position == size - 1) {
                tail = before; // the deleted node was the tail
            }
        }
        size--;
        return deletedValue;
    }

    // ---------------------------------------------------------------
    // Question 15: Write a function to search for an element in a
    // circular linked list.
    // Returns true if the value exists, otherwise false.
    // We count the visited nodes so we stop after one full circle.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public boolean search(int value) {
        if (tail == null) {
            return false;
        }
        Node current = tail.next; // head
        for (int i = 0; i < size; i++) {
            if (current.data == value) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // ---------------------------------------------------------------
    // Question 16: Write a function to split a circular linked list
    // into two halves.
    // Returns an array of two new circular lists. When the size is
    // odd, the first half gets the extra element. The original list
    // is left unchanged.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public CircularLinkedList[] splitIntoTwoHalves() {
        CircularLinkedList firstHalf = new CircularLinkedList();
        CircularLinkedList secondHalf = new CircularLinkedList();
        if (tail == null) {
            return new CircularLinkedList[]{firstHalf, secondHalf};
        }
        int firstSize = (size + 1) / 2; // first half gets the extra node
        Node current = tail.next; // head
        for (int i = 0; i < size; i++) {
            if (i < firstSize) {
                firstHalf.addLast(current.data);
            } else {
                secondHalf.addLast(current.data);
            }
            current = current.next;
        }
        return new CircularLinkedList[]{firstHalf, secondHalf};
    }

    public static void main(String[] args) {
        CircularLinkedList list = new CircularLinkedList();
        for (int value : new int[]{10, 20, 40, 50}) {
            list.addLast(value);
        }
        System.out.print("Original list: ");
        list.printList();

        // Question 13
        list.insertAtPosition(2, 30);
        System.out.print("Q13 After inserting 30 at position 2: ");
        list.printList();

        // Question 14
        int deleted = list.deleteAtPosition(0);
        System.out.println("Q14 Deleted value at position 0: " + deleted);
        System.out.print("    List now: ");
        list.printList();

        // Question 15
        System.out.println("Q15 Search for 40: " + list.search(40));
        System.out.println("Q15 Search for 99: " + list.search(99));

        // Question 16 (list is 20 -> 30 -> 40 -> 50)
        CircularLinkedList[] halves = list.splitIntoTwoHalves();
        System.out.print("Q16 First half: ");
        halves[0].printList();
        System.out.print("Q16 Second half: ");
        halves[1].printList();
    }
}
