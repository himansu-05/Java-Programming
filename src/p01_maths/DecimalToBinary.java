package p01_maths;

public class DecimalToBinary {
    public static void main(String[] args) {
        int n = 4;
        String result = decToBin(n);
        System.out.println(result);
    }
    public static String decToBin(int dec){
        String bin = "";
        while (dec > 0){
            int rem = dec % 2;
            bin = rem + bin;
            dec /= 2;
        }
        return bin;
    }
}
