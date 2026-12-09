package p02_pattern_printing;

public class Program7 {
    public static void main(String[] args) {
        int n = 5;
        char temp = 'A';
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(temp + " ");
            }
            temp++;
            System.out.println();
        }
    }
}
