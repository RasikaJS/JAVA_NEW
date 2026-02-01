package JavaLearn;

public class Pattern16 {

        public static void main(String[] args) {
            int n = 5;
            int i;
            for (i = 1; i <= n; i++) {

                for (int j = 1; j <= n; j++) {
                    if ((j == 1 && i>1 && i<n) || (i== n &&j>1 &&j<n)  ||(i== 1 && j>1 &&j<n)||(j==n && i>1 && i<n) ) {

                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }
                }
                System.out.println();
            }
        }
    }


