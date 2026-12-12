package p02_pattern_printing;

public class Program19 {
    public static void main(String[] args) {
        int n = 5;
        int stars = 1;
        for (int i = 1; i <= n ; i++) {
            for (int j = 1; j <= stars; j++) {
                System.out.print("* ");
            }
            if (i <= n /2){
                stars++;
            }else {
                stars--;
            }
            System.out.println();
        }
    }
}
