package JavaArray;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr= {2,7,11,15};
        int target=9;


        for(int i=0; i<=arr.length-1; i++){
            for (int j=arr.length-1; j>0; j--){
                if(arr[i]+arr[j]==target){
                    System.out.println(arr[i]+ "," +arr[j]);
                }
                else if( arr[i]+arr[j]< target){
                    i++;
                }
                else{
                    j--;
                }
            }
        }
    }
}
