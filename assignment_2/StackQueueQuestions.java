package assignment_2;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Stack;

public class StackQueueQuestions {

    public static String reverseStringUsingStack(String text) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < text.length(); i++) {
            stack.push(text.charAt(i));
        }
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        return reversed.toString();
    }

    public static Stack<Integer> sortStack(Stack<Integer> stack) {
        Stack<Integer> sorted = new Stack<>();
        while (!stack.isEmpty()) {
            int value = stack.pop();
            while (!sorted.isEmpty() && sorted.peek() < value) {
                stack.push(sorted.pop());
            }
            sorted.push(value);
        }
        return sorted;
    }

    public static Queue<Integer> reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }
        while (!stack.isEmpty()) {
            queue.offer(stack.pop());
        }
        return queue;
    }

    static class MinPriorityQueue {
        private final ArrayList<Integer> elements = new ArrayList<>();

        public void enqueue(int value) {
            int i = 0;
            while (i < elements.size() && elements.get(i) < value) {
                i++;
            }
            elements.add(i, value);
        }

        public int dequeue() {
            if (elements.isEmpty()) {
                throw new IllegalStateException("The queue is empty.");
            }
            return elements.remove(0);
        }

        public int peek() {
            if (elements.isEmpty()) {
                throw new IllegalStateException("The queue is empty.");
            }
            return elements.get(0);
        }

        public boolean isEmpty() {
            return elements.isEmpty();
        }

        @Override
        public String toString() {
            return elements.toString();
        }
    }

    public static Queue<Integer> mergeSortedQueues(
            Queue<Integer> first, Queue<Integer> second) {
        Queue<Integer> a = new ArrayDeque<>(first);
        Queue<Integer> b = new ArrayDeque<>(second);
        Queue<Integer> merged = new ArrayDeque<>();

        while (!a.isEmpty() && !b.isEmpty()) {
            if (a.peek() <= b.peek()) {
                merged.offer(a.poll());
            } else {
                merged.offer(b.poll());
            }
        }
        while (!a.isEmpty()) {
            merged.offer(a.poll());
        }
        while (!b.isEmpty()) {
            merged.offer(b.poll());
        }
        return merged;
    }

    public static void main(String[] args) {

        System.out.println("Q1 Reverse of \"Data\": "
                + reverseStringUsingStack("Data"));

        Stack<Integer> stack = new Stack<>();
        for (int value : new int[]{5, 1, 4, 2, 3}) {
            stack.push(value);
        }
        Stack<Integer> sorted = sortStack(stack);
        System.out.print("Q2 Sorted stack, popped in order: ");
        while (!sorted.isEmpty()) {
            System.out.print(sorted.pop() + " ");
        }
        System.out.println();

        Queue<Integer> queue = new ArrayDeque<>();
        for (int value : new int[]{1, 2, 3, 4}) {
            queue.offer(value);
        }
        System.out.println("Q3 Reversed queue: " + reverseQueue(queue));

        MinPriorityQueue priorityQueue = new MinPriorityQueue();
        for (int value : new int[]{30, 10, 20, 5}) {
            priorityQueue.enqueue(value);
        }
        System.out.println("Q4 Priority queue (smallest first): "
                + priorityQueue);
        System.out.print("   Dequeued in order: ");
        while (!priorityQueue.isEmpty()) {
            System.out.print(priorityQueue.dequeue() + " ");
        }
        System.out.println();

        Queue<Integer> firstQueue = new ArrayDeque<>();
        for (int value : new int[]{1, 3, 5}) {
            firstQueue.offer(value);
        }
        Queue<Integer> secondQueue = new ArrayDeque<>();
        for (int value : new int[]{2, 4, 6}) {
            secondQueue.offer(value);
        }
        System.out.println("Q5 Merged sorted queue: "
                + mergeSortedQueues(firstQueue, secondQueue));
    }
}
