package JavaArray;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 2, 3, 3};
        int res = 1; // first no is always unique
        int place = 0;

        int n = arr.length;

        while (place < n - 1) {
            if (arr[place] != arr[place + 1]) {
                res++;
            }
            place++;
        }
            System.out.println("No of Unique :" + res);
        }
    }

// place
