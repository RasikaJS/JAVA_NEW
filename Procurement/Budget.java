package Procurement;

import java.util.Scanner;

public class Budget {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println(" Budget of project:");
        int budget=sc.nextInt();
        System.out.println(" Total pricing of product:");
        int price=sc.nextInt();
        if(price< budget){
            System.out.println(" proceed");
        }else
        {
            System.out.println("Exceeded budget");
        }

    }
}
