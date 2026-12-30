package assignment_2;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Stack;

/**
 * Data Structure - Assignment 2 (Stack & Queue Questions 1-5)
 *
 * Stack: LIFO (Last In, First Out) - push/pop work on the top.
 * Queue: FIFO (First In, First Out) - enqueue at the rear,
 * dequeue from the front.
 */
public class StackQueueQuestions {

    // ---------------------------------------------------------------
    // Question 1: Write a function to reverse a string using Stack.
    // Push every character, then pop them: because a stack is LIFO,
    // the characters come out in reverse order.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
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

    // ---------------------------------------------------------------
    // Question 2: Write a function to sort a stack using only
    // another Stack.
    // The returned stack has the smallest element on top, so popping
    // it gives the values in ascending order.
    // Idea: keep the helper stack sorted. For each value taken from
    // the input, move larger values back to the input, then push it.
    // Time complexity: O(n^2) in the worst case.
    // ---------------------------------------------------------------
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

    // ---------------------------------------------------------------
    // Question 3: Write a function to reverse the order of elements
    // in a queue.
    // Move all elements into a stack, then back into the queue:
    // the stack reverses their order.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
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

    // ---------------------------------------------------------------
    // Question 4: Implement a priority queue where the smallest
    // element is dequeued first.
    // Elements are kept in a list sorted in ascending order, so the
    // smallest element is always at index 0 (the front).
    // enqueue: O(n) to find the right place. dequeue/peek: O(n)
    // because removing index 0 shifts the remaining elements.
    // ---------------------------------------------------------------
    static class MinPriorityQueue {
        private final ArrayList<Integer> elements = new ArrayList<>();

        public void enqueue(int value) {
            int i = 0;
            while (i < elements.size() && elements.get(i) < value) {
                i++;
            }
            elements.add(i, value); // insert keeping ascending order
        }

        public int dequeue() {
            if (elements.isEmpty()) {
                throw new IllegalStateException("The queue is empty.");
            }
            return elements.remove(0); // smallest element leaves first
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

    // ---------------------------------------------------------------
    // Question 5: Write a function to merge two sorted queues into a
    // single sorted queue.
    // Both queues are sorted in ascending order (smallest at front).
    // Repeatedly take the smaller front element. Copies are used so
    // the two original queues are not changed.
    // Time complexity: O(n + m)
    // ---------------------------------------------------------------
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
        // Question 1
        System.out.println("Q1 Reverse of \"Data\": "
                + reverseStringUsingStack("Data"));

        // Question 2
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

        // Question 3
        Queue<Integer> queue = new ArrayDeque<>();
        for (int value : new int[]{1, 2, 3, 4}) {
            queue.offer(value);
        }
        System.out.println("Q3 Reversed queue: " + reverseQueue(queue));

        // Question 4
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

        // Question 5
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
