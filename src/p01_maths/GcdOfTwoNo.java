package p01_maths;

public class GcdOfTwoNo {
    public static void main(String[] args) {
        int n1 = 12;
        int n2 = 8;
        int result = gcd(n1, n2);
        System.out.println(result);
    }
    public static int gcd(int n1, int n2){
        int gcd = 0;
        int small = n1;
        if(n2 < small){
            small = n2;
        }
        for (int i = small; i >= 1; i--) {
            if (n1 % i == 0 && n2 % i == 0){
                gcd = i;
                break;
            }
        }
        return gcd;
    }
}
