package p02_pattern_printing;

public class Program6 {
    public static void main(String[] args) {
        int n = 5;
        int temp = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.printf("%3d",temp);
                temp++;
            }
            System.out.println();
        }
    }
}
