package JavaLearn;

public class MaxMinArrayElement {
    public static void main(String[] args) {
        int[] arr = {3, 56, 78, 90, 45, 36, 57, 89};
        int min = arr[0];
        int max = arr[0];

        for (int i = 0; i <= arr.length - 1; i++) {
            if (arr[i] < min) {
            min = arr[i];

        }
            if (arr[i] > max) {
            max = arr[i];
        }
    }
        System.out.println(" Min element in array: " +min);
        System.out.println(" Max element in array: " +max);
    }
}
