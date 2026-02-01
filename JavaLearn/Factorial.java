package JavaLearn;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Factorial {

        public static void main(String[] args) {
            int fact=1;
            System.out.println("Enter the No");
            Scanner sc=new Scanner(System.in);
            int a= sc.nextInt();

            System.out.println(" Factorial of " +a+ ": " );
            for(int i= 1;i<=a;i++){
            //fact*=i;
                    System.out.println(i);
                }
            }
           // System.out.println("Factorial of "+ a+" : " +fact);
        }


