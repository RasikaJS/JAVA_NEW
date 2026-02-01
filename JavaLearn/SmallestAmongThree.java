package JavaLearn;

import java.util.Scanner;

public class SmallestAmongThree {
    public static void main(String[] args) {
        System.out.println("Enter No:");
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        if(a<b && a<c) {
            System.out.println(a+ " is small");
        }
        else if(b<a && b<c ){
            System.out.println( b+ " is small");
        }else
        {
            System.out.println(c+ " is small");
        }
    }
}
