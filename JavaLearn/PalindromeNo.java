package JavaLearn;
import java.util.Scanner;

public class PalindromeNo {
    public static void main(String[] args) {
        System.out.println("Enter the no:-");
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        int original = b;

        int rev = 0;
        while (b > 0) {
            int digit = b % 10;
            rev = rev * 10 + digit;
            b /= 10;

        }
        if( original ==rev){
            System.out.println(original+ " is Palindrome No");
        }
        else{
            System.out.println(original+ " is not Palindrome No");
        }

    }
}
