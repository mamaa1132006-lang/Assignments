package assignment_1;

public class CircularLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node tail;
    private int size;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (tail == null) {
            tail = newNode;
            tail.next = tail;
        } else {
            newNode.next = tail.next;
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public void printList() {
        if (tail == null) {
            System.out.println("(empty)");
            return;
        }
        Node current = tail.next;
        for (int i = 0; i < size; i++) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("(back to " + tail.next.data + ")");
    }

    private Node nodeAt(int position) {
        Node current = tail.next;
        for (int i = 0; i < position; i++) {
            current = current.next;
        }
        return current;
    }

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
            tail.next = tail.next.next;
        } else {
            Node before = nodeAt(position - 1);
            deletedValue = before.next.data;
            before.next = before.next.next;
            if (position == size - 1) {
                tail = before;
            }
        }
        size--;
        return deletedValue;
    }

    public boolean search(int value) {
        if (tail == null) {
            return false;
        }
        Node current = tail.next;
        for (int i = 0; i < size; i++) {
            if (current.data == value) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public CircularLinkedList[] splitIntoTwoHalves() {
        CircularLinkedList firstHalf = new CircularLinkedList();
        CircularLinkedList secondHalf = new CircularLinkedList();
        if (tail == null) {
            return new CircularLinkedList[]{firstHalf, secondHalf};
        }
        int firstSize = (size + 1) / 2;
        Node current = tail.next;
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

        list.insertAtPosition(2, 30);
        System.out.print("Q13 After inserting 30 at position 2: ");
        list.printList();

        int deleted = list.deleteAtPosition(0);
        System.out.println("Q14 Deleted value at position 0: " + deleted);
        System.out.print("    List now: ");
        list.printList();

        System.out.println("Q15 Search for 40: " + list.search(40));
        System.out.println("Q15 Search for 99: " + list.search(99));

        CircularLinkedList[] halves = list.splitIntoTwoHalves();
        System.out.print("Q16 First half: ");
        halves[0].printList();
        System.out.print("Q16 Second half: ");
        halves[1].printList();
    }
}
