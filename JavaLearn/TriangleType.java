package JavaLearn;

import java.util.Scanner;

public class TriangleType {
    public static void main(String[] args) {
        System.out.println(" Enter the Side of Triangle:");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a + b > c || b + c > a || a + c > b) {
            if ( a== b && b==c) {
                System.out.println(" This is equilateral triangle ");
            }
           else  if (a == b || b == c || c == a) {
                 System.out.println(" This is isosceles triangle");
             }
            else {
                System.out.println(" this is Scalene triangle");
            }

        } else {
            System.out.println(" Triangle is invalid");
        }
    }
}


