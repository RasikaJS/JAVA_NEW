package JavaLearn;
import java.util.Scanner;
public class AdditionOfNo {
    public static void main(String[] args) {
        System.out.println("Please Give Two Nos:-");
        Scanner sc= new Scanner(System.in);
        int a= sc.nextInt();
        int b= sc.nextInt();

        System.out.println(" Addition of Two No " +a+" and " +b+ " are: " +(a+b)  );
    }
}
