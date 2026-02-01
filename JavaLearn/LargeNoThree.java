package JavaLearn;

import java.util.Scanner;

public class LargeNoThree {
    public static void main(String[] args) {
        System.out.println("Enter No:");
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        if(a>b && a>c) {
            System.out.println("No " +a+ " is larger");
        }
        else if (a<b && b>c){
            System.out.println("No " +b+ " is larger");
        }
        else{
            System.out.println("No " +c+ " is larger");
        }
    }
}
