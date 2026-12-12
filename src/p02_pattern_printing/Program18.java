package p02_pattern_printing;

public class Program18 {
    public static void main(String[] args) {
        int n = 5;
        int spaces = 0;
        int stars = n;
        for (int i = 1; i <= n ; i++) {
            for (int j = 1; j <= spaces ; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= stars; j++) {
                System.out.print("* ");
            }
            if (i <= n /2){
                stars = stars - 2;
                spaces++;
            }else {
                stars = stars + 2;
                spaces--;
            }
            System.out.println();
        }
    }
}
