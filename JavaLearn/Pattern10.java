package JavaLearn;

public class Pattern10 {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == j || j == 1 || j == n || i + j == n + 1) {
                    System.out.print("X  ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }
}