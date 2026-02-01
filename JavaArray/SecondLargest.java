package JavaArray;

public class SecondLargest {
    public static void main(String[] args) {

        //logics - max
        // max<arr[i]; secondLargest= ; larget< max;

        int[] arr={ 12,35,1,10,34,-1,-56};

         int max=Integer.MIN_VALUE ;
         int secondMax = Integer.MIN_VALUE;

       for (int i=0; i< arr.length; i++) {
           if (arr[i] > max) {
               secondMax = max;
               max = arr[i];
           } else if (arr[i] > secondMax && arr[i] != max) {
               secondMax = arr[i];
           }
       }
           System.out.println(secondMax);


    }
}
