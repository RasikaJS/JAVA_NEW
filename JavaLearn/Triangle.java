package JavaLearn;
import java.util. Scanner;

public class Triangle {
    public static void main(String[] args) {
        System.out.println(" Enter the Side of Triangle:");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a + b > c || b + c > a || a + c > b) {
            System.out.println(" Triangle is valid");
        } else {
            System.out.println(" Triangle is invalid");
        }
    }
}
