package assignment_1;

import java.util.HashSet;

public class DoublyLinkedList {

    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;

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

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void removeDuplicates() {
        HashSet<Integer> seen = new HashSet<>();
        Node current = head;
        while (current != null) {
            Node nextNode = current.next;
            if (seen.contains(current.data)) {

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

    public void printReverse() {
        Node current = tail;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        }
        System.out.println("null");
    }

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

        list.removeDuplicates();
        System.out.print("Q10 After removing duplicates: ");
        list.printList();

        System.out.print("Q11 Traversed in reverse: ");
        list.printReverse();

        System.out.println("Q12 Search for 30: " + list.search(30));
        System.out.println("Q12 Search for 99: " + list.search(99));
    }
}
