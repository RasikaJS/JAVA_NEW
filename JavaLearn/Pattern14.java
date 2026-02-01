package JavaLearn;

public class Pattern14 {
    public static void main(String[] args) {
        int n = 5;
        int i;
        for (i = 1; i <= n; i++)
        {

            for (int j = 1; j <= n; j++) {
                if (j == 1 || j == n || i== (n+1) / 2) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.print(" ");
            System.out.print(" ");

            for (int j = 1; j <= n; j++)
            {
                if (i == 1 || i == n || j == (n +1) / 2) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.print(" ");
            System.out.print(" ");

            for (int j = 1; j <= n; j++)
            {
                if (i == 1 ||  j == (n+1) / 2)
                {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

                System.out.println();
}
}
}


