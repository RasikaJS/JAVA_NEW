package JavaLearn;


import java.util.Scanner;

    public class  LargeNo {
        public static void main(String[] args) {
            System.out.println("Enter No:");
            Scanner sc= new Scanner(System.in);
            int a=sc.nextInt();
            int b=sc.nextInt();

            if(a>b) {
                System.out.println("No " +a+ " is larger");
            }
            else{
                System.out.println("No " +b+ " is larger");
            }
        }

    }

