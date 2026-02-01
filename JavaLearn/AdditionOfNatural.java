package JavaLearn;
import java.util.Scanner;

public class AdditionOfNatural {
    public static void main(String[] args) {
        int sum=0;
        System.out.println("Enter the Two Natural No:");
        Scanner sc=new Scanner(System.in);
        int b= sc.nextInt();
        for(int i= 1;i<=b;i++){
            sum+=i;
        }
        System.out.println("Sum: " +sum);
    }
}
