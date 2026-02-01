package JavaLearn;

import java.util.Scanner;

public class CelciusToFahrenheit {
    public static void main(String[] args) {
        System.out.println(" Enter the remote temperature in celsius: ");
        Scanner sc=new Scanner (System.in);
        int c= sc.nextInt();
        System.out.println(" Temperature in Fahrenheit: " + (1.8*c +32));

        }
    }

