package JavaLearn;
import java.util.Scanner;


public class DivisibleThreeFive {
    public static void main(String[] args) {
        System.out.println(" Enter the No: ");
        Scanner SC= new Scanner(System.in);
        int  a= SC.nextInt();

        if(a%3==0 && a%5==0){
            System.out.println(a+ " is divisible by 3 and 5");
        }
        else if(a%3==0){
            System.out.println(a+ " is divisible by only 3");
        }
        else if(a%5==0){
            System.out.println(a+ " is divisible by only 5");
        }
        else{
            System.out.println(a+ " is not divisible by  3 and 5");
        }

    }
}
