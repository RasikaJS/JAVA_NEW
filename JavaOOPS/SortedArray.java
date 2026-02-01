package JavaArray;

import org.w3c.dom.ls.LSOutput;

public class SortedArray {
    public static void main(String[] args) {
        boolean isSorted = true;
        int [] arr= {10, 75, 89,67,48, 77,40};
        for (int i=0; i<arr.length-1; i++) {

            if (arr[i] > arr[i + 1]) {
                isSorted = false;
                break;
            }
        }
        if (isSorted)
             System.out.println(" Array is sorted");
        else
            System.out.println("Array is not sorted");

    }
}
