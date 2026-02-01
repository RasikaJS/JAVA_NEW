package JavaLearn;

import java.util.Scanner;

public class PrimeNo {
    public static void main(String[] args) {
        Scanner SC= new Scanner(System.in);
        System.out.println("Enter the No:");
        int  a= SC.nextInt();

        if(a%2==0 && a%a==0){
            System.out.println(a+ " is prime no");
        }
        else{
            System.out.println(a+ " is not prime no");
        }

    }
}
