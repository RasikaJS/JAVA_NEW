package JavaLearn;

public class AverageElement {
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50,60};
        int sum = 0;

        for(int i=0; i<=arr.length-1; i++) {
            //    System.out.println(arr[i]);

            // sum of array

            sum = sum+ arr[i];
        }
        System.out.println("Average of Array: "+(sum/2) );
    }
}
