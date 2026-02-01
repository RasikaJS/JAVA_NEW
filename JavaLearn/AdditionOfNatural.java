package JavaLearn;
import java.util.Scanner;

public class AdditionOfNatural {
    public static void main(String[] args) {
        int sum=0;
        System.out.println("Enter the Two Natural No:");
        Scanner sc=new Scanner(System.in);
        int a= sc.nextInt();
        for(int i= 1;i<=a;i++){
            sum+=i;
        }
        System.out.println("Sum: " +sum);
    }
}
