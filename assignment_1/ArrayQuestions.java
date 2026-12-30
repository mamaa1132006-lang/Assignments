package assignment_1;

import java.util.Arrays;
import java.util.Random;

public class ArrayQuestions {

    public static int[] cloneArray(int[] array) {
        int[] copy = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            copy[i] = array[i];
        }
        return copy;

    }

    public static int[] removeRandomElement(int[] array) {
        if (array.length == 0) {
            return array;
        }
        int randomIndex = new Random().nextInt(array.length);
        System.out.println("Random index removed: " + randomIndex
                + " (value = " + array[randomIndex] + ")");
        return removeAtIndex(array, randomIndex);
    }

    public static int[] removeSpecificElement(int[] array, int value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                return removeAtIndex(array, i);
            }
        }
        System.out.println("Value " + value + " was not found.");
        return array;
    }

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

        int[] cloned = cloneArray(numbers);
        cloned[0] = 99;
        System.out.println("Q1 Cloned array (first value changed): "
                + Arrays.toString(cloned));
        System.out.println("   Original is unchanged: "
                + Arrays.toString(numbers));

        System.out.println("Q2 After removing a random element: "
                + Arrays.toString(removeRandomElement(numbers)));

        System.out.println("Q3 After removing 30: "
                + Arrays.toString(removeSpecificElement(numbers, 30)));

        int[] toReverse = {1, 2, 3, 4, 5};
        System.out.println("Q4 Reversed array: "
                + Arrays.toString(reverseArray(toReverse)));
    }
}
