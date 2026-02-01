package Procurement;

import java.util.Scanner;

public class DeliveryTimeLine {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Please specify of the delivery timeline  of product( in days:)");
        int warranty=sc.nextInt();
        if(warranty<= 7){
            System.out.println(" Fast Delivery");
        }else
        {
            System.out.println("Normal Delivery");
        }

    }
}
