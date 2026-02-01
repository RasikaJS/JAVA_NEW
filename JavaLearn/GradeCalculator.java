package JavaLearn;

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        System.out.println("Enter Your Marks: ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Marks of English out of 100: ");
        int a = sc.nextInt();
        System.out.println("Marks of Maths out of 100: ");
        int b = sc.nextInt();
        System.out.println("Marks of Hindi out of 100: ");
        int c = sc.nextInt();
        System.out.println("Marks of Third lang out of 100: ");
        int e = sc.nextInt();
        System.out.println("Marks of Science out of 100: ");
        int d = sc.nextInt();
        System.out.println("Marks of Social Science out of 100: ");
        int f = sc.nextInt();

        int total = a + b + c + d + e + f;
        int percentage = total / 6;

        System.out.println(" Your Total Marks :" + total);
        System.out.println(" Your Percentages are:" + percentage);

        char grade;

        if (percentage >= 90) {
            grade = 'A';
        } else if (percentage >= 80) {
            grade = 'B';
        } else if (percentage >= 70) {
            grade = 'C';
        } else if (percentage >= 60) {
            grade = 'D';
        } else
            grade = 'F';


        switch (grade) {
            case 'A':
                System.out.println("Your Grade is: A");
                System.out.println("Excellent");
                break;

            case 'B':
                System.out.println("Your Grade is: B");
                System.out.println("Very Good");
                break;

            case 'C':
                System.out.println("Your Grade is: C");
                System.out.println("Good");
                break;

            case 'D':
                System.out.println("Your Grade is: D");
                System.out.println("Pass");
                break;

            case 'F':
                System.out.println("Your Grade is: F");
                System.out.println("Fail");
                break;
        }

    }
}

