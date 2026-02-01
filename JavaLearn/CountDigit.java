package JavaLearn;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class CountDigit {
    public static void main(String[] args) {
        System.out.println("Enter No:-");
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        int count = 0;
        while (b > 0) {
            int digit = b % 10;

            count++;
            b /= 10;
        }

        System.out.println(count);
    }





}
