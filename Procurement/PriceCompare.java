package Procurement;
import java.util.Scanner;

public class PriceCompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner( System.in);

        System.out.println(" Vendor1 Total Price:");
        int v1= sc.nextInt();

        System.out.println(" Vendor2 Total Price:");
        int v2= sc.nextInt();

        if(v1<v2){
            System.out.println("Procure item from vendor 1 ");
        } else {
            System.out.println(" Procure item from vendor 2");
        }
    }
}
