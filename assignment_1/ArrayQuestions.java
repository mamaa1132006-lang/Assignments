package assignment_1;

import java.util.Arrays;
import java.util.Random;

/**
 * Data Structure - Assignment 1 (Array Questions 1-4)
 *
 * Note: Java arrays have a fixed size, so "removing" an element means
 * creating a new, shorter array without that element.
 */
public class ArrayQuestions {

    // ---------------------------------------------------------------
    // Question 1: Write a program to clone an array.
    // A clone is a new array with the same values. Changing the clone
    // does not change the original array.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public static int[] cloneArray(int[] array) {
        int[] copy = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            copy[i] = array[i];
        }
        return copy;
        // Java also provides a ready method: return array.clone();
    }

    // ---------------------------------------------------------------
    // Question 2: Write a program in Java to remove a random element
    // from an array.
    // We choose a random index, then copy every element except the
    // element at that index into a new array.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public static int[] removeRandomElement(int[] array) {
        if (array.length == 0) {
            return array;
        }
        int randomIndex = new Random().nextInt(array.length);
        System.out.println("Random index removed: " + randomIndex
                + " (value = " + array[randomIndex] + ")");
        return removeAtIndex(array, randomIndex);
    }

    // ---------------------------------------------------------------
    // Question 3: Write a program in Java to remove a specific element
    // from an array.
    // Only the first occurrence of the value is removed. If the value
    // is not found, the original array is returned unchanged.
    // Time complexity: O(n)
    // ---------------------------------------------------------------
    public static int[] removeSpecificElement(int[] array, int value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                return removeAtIndex(array, i);
            }
        }
        System.out.println("Value " + value + " was not found.");
        return array;
    }

    // Helper method used by Questions 2 and 3:
    // returns a new array without the element at the given index.
    private static int[] removeAtIndex(int[] array, int index) {
        int[] result = new int[array.length - 1];
        int j = 0;
        for (int i = 0; i < array.length; i++) {
            if (i != index) {
                result[j++] = array[i];
            }
        }
        return result;
    }

    // ---------------------------------------------------------------
    // Question 4: Write a Java program to reverse an array.
    // Two pointers start from both ends and swap values until they meet.
    // Time complexity: O(n), extra space: O(1)
    // ---------------------------------------------------------------
    public static int[] reverseArray(int[] array) {
        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
        return array;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Original array: " + Arrays.toString(numbers));

        // Question 1
        int[] cloned = cloneArray(numbers);
        cloned[0] = 99;
        System.out.println("Q1 Cloned array (first value changed): "
                + Arrays.toString(cloned));
        System.out.println("   Original is unchanged: "
                + Arrays.toString(numbers));

        // Question 2
        System.out.println("Q2 After removing a random element: "
                + Arrays.toString(removeRandomElement(numbers)));

        // Question 3
        System.out.println("Q3 After removing 30: "
                + Arrays.toString(removeSpecificElement(numbers, 30)));

        // Question 4 (use a fresh array because reverse works in place)
        int[] toReverse = {1, 2, 3, 4, 5};
        System.out.println("Q4 Reversed array: "
                + Arrays.toString(reverseArray(toReverse)));
    }
}
