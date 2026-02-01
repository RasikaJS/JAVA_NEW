package Procurement;
import java.util.Scanner;

public class WarrantyProduct {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Please specify of the warranty of product( in year:)");
        int warranty=sc.nextInt();
        if(warranty>= 3){
            System.out.println(" Warranty of product is extended");
        }else
        {
            System.out.println(" Standard warranty of product");
        }

    }
}
