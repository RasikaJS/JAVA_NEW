package JavaLearn;
import java.util.Scanner;

public class PositiveNegativeNo {
    public static void main(String[] args) {
        System.out.println("Enter the no: ");
        Scanner sc=new Scanner( System.in);
         int no=sc.nextInt();

        if(no>0) {
            System.out.println(no + " is Positive NO");
        }
            else if(no<0) {
            System.out.println(no + " is Negative No");
        }
            else{
            System.out.println("No is zero");
        }
    }
}
