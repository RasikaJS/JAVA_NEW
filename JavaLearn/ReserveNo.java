package JavaLearn;
import java.util.Scanner;

public class ReserveNo {
    public static void main(String[] args) {
        System.out.println("Enter the no:-");
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        int rev = 0;
        while (b > 0) {
            int digit = b % 10;
            rev = rev * 10 + digit;
            b /= 10;

        }
        System.out.println("Reverse No of given No : " + rev);
    }
}
