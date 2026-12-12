package p02_pattern_printing;

public class Program14 {
    public static void main(String[] args) {
        int n = 5;
        int stars = 2 * n - 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i - 1 ; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= stars ; j++) {
                System.out.print("* ");
            }
            stars = stars - 2;
            System.out.println();
        }
    }
}
