package JavaLearn;
import java.util.Scanner;

public class SwapTwoNo {
    public static void main(String[] args) {
        System.out.println("Give two No:-");
        Scanner sc= new Scanner(System.in);
        int a= sc.nextInt();
        int b= sc.nextInt();
        System.out.println("No Before Swapping: " +a+ " ," +b);
         a= a+b; // a=8 b=9   a=17  b=a-b=17-9=8 ,  a=a-b=17-8=9
         b=a-b;
         a=a-b;
        System.out.println(" No After Swapping: " +a+ " ," +b );

    }
}
