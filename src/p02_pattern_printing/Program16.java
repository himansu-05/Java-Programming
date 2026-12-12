package p02_pattern_printing;

public class Program16 {
    public static void main(String[] args) {
        int n = 5;
        int spaces = n / 2;
        int stars = 1;
        for (int i = 1; i <= n ; i++) {
            int num = 1;
            for (int j = 1; j <= spaces ; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= stars; j++) {
                System.out.print(num + " ");
                num++;
            }
            if (i <= n /2){
                stars = stars + 2;
                spaces--;
            }else {
                stars = stars - 2;
                spaces++;
            }
            System.out.println();
        }
    }
}
