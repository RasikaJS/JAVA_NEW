package JavaLearn;

import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        System.out.println("Enter the Year:");
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        if( a/4==0 &&  a/400==0)
        {
            System.out.println( a+ " is Leap year " );
        }else{
            System.out.println(a+ " is not Leap Year");
        }
    }
}
