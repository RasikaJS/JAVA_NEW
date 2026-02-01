package JavaLearn;

public class ReverseArray {
    public static void main(String[] args) {
        int [] arr={10, 20, 30,40,50};

        for(int i = arr.length+1; i > 1; i--){

            System.out.println( " Reverse of Given array: " +arr[i]);
        }
    }
}
