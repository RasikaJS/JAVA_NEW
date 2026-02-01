package JavaLearn;
import java.util.Scanner;


public class AreaOfRectangle {
    public static void main(String[] args) {
        System.out.println(" Enter the length of Rectangle:");
         Scanner sc= new Scanner(System.in);
         int l= sc.nextInt();
        System.out.println(" Enter the breadth Rectangle:");
        int b= sc.nextInt();
        System.out.println("Area of Rectangle: " +(l*b) );
    }
}
