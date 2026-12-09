package p02_pattern_printing;

public class Program13 {
    public static void main(String[] args) {
        int n = 5;
//        int spaces = 4;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
//            spaces--;
            System.out.println();
        }
    }
}
