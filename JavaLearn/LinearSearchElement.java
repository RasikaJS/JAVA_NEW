package JavaLearn;

public class LinearSearchElement {
    public static void main(String[] args) {
       int[] arr={30, 40, 50, 60, 70 ,80 ,90,100,10,20};
       int target=20;
       boolean found=false;

       for(int i=0; i<arr.length; i++) {
           if (target == arr[i]) {
               System.out.println(" Element is exist");
               System.out.println(" Index no of Element:" + i);
               found=true;
               break;
           }
       }
       if(!found){
               System.out.println("Element is does not exit");
           }
       }
    }

