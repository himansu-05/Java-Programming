package p01_maths;

public class ArmstrongNo {
    public static void main(String[] args) {
        int n = 153;
        if (isArmstrong(n)){
            System.out.println("Armstrong Number");
        }else {
            System.out.println("Not a Armstrong Number");
        }
    }

    public static boolean isArmstrong(int n){
        int length = (int)Math.log10(n) + 1;
        int sum = 0;
        int temp = n;
        while (n > 0 ){
            int rem = n % 10 ;
            sum += Math.pow(rem, length);
            n /= 10;
        }
        return sum == temp;
    }
}
