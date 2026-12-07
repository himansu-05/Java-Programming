package p01_maths;

public class BinaryToDecimal {
    public static void main(String[] args) {
        int n = 100;
        int result = binToDec(n);
        System.out.println(result);
    }

    public static int binToDec(int bin){
        int dec = 0;
        int power = 0;
        while (bin > 0){
            int rem = bin % 10;
            dec += (int) Math.pow(2, power) * rem;
            bin /= 10;
            power++;
        }
        return dec;
    }
}
