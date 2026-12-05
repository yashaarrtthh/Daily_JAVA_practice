public class binnaryToDecimal {
    public static int binToDec(int n){
        int decNum = 0;
        int pow = 0;
        while (n>0){
            int lastDigit = n%10;
            decNum += lastDigit * Math.pow(2, pow);
            pow++;
            n/=10;
        }
        return decNum;
    }
    public static void main(String[] args) {
        int n = 101;
        System.out.println("Decimal value of " + n + " is " + binToDec(n));
    }
}
