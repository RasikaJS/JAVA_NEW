package JavaLearn;

public class Pattern17 {

    public static void main(String[] args) {
        int n = 11;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i+j <= n/2+ 2|| j-i >= (n-1)/2|| i -j >= n/2||  i+j >= n+(n+1)/2 ){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.print("      ");

            for (int j = 1; j <= n; j++) {
                if (j==1 || i==1 || i==n|| j==n ||i+j <= n/2+ 2|| j-i >= (n-1)/2|| i -j >= n/2||  i+j >= n+(n+1)/2 ){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.print("   ");

            for (int j = 1; j <= n; j++) {
                if (i+j <=(n+1)/2 ){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.print("");


            for (int j = 1; j <= n; j++) {
                if (i+j == n/2+ 2|| j-i == (n-1)/2 || i==(n+1)/2){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");

                }
            }

            System.out.print("    ");

            for (int j = 1; j <= n; j++) {
                if (((i+j >= n/2+ 2) && i==(n+1)/2 || j-i == (n-1)/2 || i==(n+1)/2)){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");

                }
            }

            System.out.println();
        }
    }
    }

