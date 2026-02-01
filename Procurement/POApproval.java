package Procurement;

import java.util.Scanner;

public class POApproval {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the Amount of PO:");
        double amount = sc.nextDouble();

        String Location;
        Scanner b = new Scanner(System.in);
        System.out.println(" Enter Location of purchase:");
        String location = b.nextLine();

        if (amount > 500000) {
            System.out.println("PO approved by CEO");

        } else if (amount > 100000) {
            System.out.println("PO approved by Vice President");

        } else if (amount >= 10000) {
            System.out.println("PO approved by IT Head");

        } else {
            if (location.equals("HO") || location.equals("BottlingPlant")) {
                System.out.println("PO approved by Manager 1");

            } else if (location.equals("Mahul") || location.equals("JNPT")
                    || location.equals("Mangalore") || location.equals("Kochi")) {
                System.out.println("PO approved by Manager 2");

            } else {
                System.out.println("PO approved by  Manager 3");
            }
        }

    }


}

