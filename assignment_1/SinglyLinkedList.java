package assignment_1;

public class SinglyLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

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

    public int size() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void concatenate(SinglyLinkedList other) {
        if (other == null || other.head == null) {
            return;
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

    public void rotateRight(int k) {
        if (head == null || head.next == null || k == 0) {
            return;
        }
        int n = size();
        k = k % n;
        if (k == 0) {
            return;
        }

        Node newTail = head;
        for (int i = 0; i < n - k - 1; i++) {
            newTail = newTail.next;
        }
        Node newHead = newTail.next;
        newTail.next = null;

        Node last = newHead;
        while (last.next != null) {
            last = last.next;
        }
        last.next = head;
        head = newHead;
    }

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

        Node current = head;
        for (int i = 0; i < position - 1; i++) {
            current = current.next;
        }
        current.next = current.next.next;
    }

    public static void main(String[] args) {

        SinglyLinkedList first = new SinglyLinkedList();
        first.addLast(10);
        first.addLast(20);
        SinglyLinkedList second = new SinglyLinkedList();
        second.addLast(30);
        second.addLast(40);
        first.concatenate(second);
        System.out.print("Q5 Concatenated list: ");
        first.printList();

        SinglyLinkedList list = new SinglyLinkedList();
        for (int value : new int[]{1, 2, 3, 4, 5}) {
            list.addLast(value);
        }
        list.rotateRight(2);
        System.out.print("Q6 Rotated right by 2: ");
        list.printList();

        System.out.println("Q7 Position of 1 (1-based): "
                + list.searchPosition(1));
        System.out.println("Q8 Index of 1 (0-based): " + list.indexOf(1));
        System.out.println("Q8 Index of 99 (not found): " + list.indexOf(99));

        list.removeAtPosition(0);
        System.out.print("Q9 After removing position 0: ");
        list.printList();
    }
}
