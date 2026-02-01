package JavaLearn;

import java.util.Scanner;

public class EvenOddNo{
    public static void main(String[] args) {
        System.out.println("Enter No:");
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();

        if(a%2==0)
        {
            System.out.println("No is even");
     }
        else{
                System.out.println("No is odd");
        }
        }

}
