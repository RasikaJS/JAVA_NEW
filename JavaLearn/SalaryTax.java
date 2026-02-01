package JavaLearn;

import java.util.Scanner;
public class SalaryTax {
    public static void main(String[] args) {
        double standardDeduction=50000;
        double deduction80C=150000;

        Scanner sc= new Scanner(System.in);
        System.out.println("Enter your Salary");

        double salary=sc.nextDouble();

        //
        double taxableIncome= salary- standardDeduction-deduction80C;

        if(taxableIncome<0) {
            taxableIncome = 0;
        }
        double tax=0;

        // tax calculation
        if(taxableIncome <= 250000) {
            tax=0;
        }



    }

}
