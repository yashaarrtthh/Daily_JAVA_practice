
public class palindrome {
    public static boolean ispalindrome(int num){
        int copyNum = num;
        int reverse = 0;
        while(num>0){
            int lastDigit = num%10;
            reverse = reverse*10 + lastDigit;
            num = num/10;   
        }
        return copyNum == reverse;
    }
    public static void main(String[] args) {
        System.out.println(ispalindrome(12321));
        System.out.println(ispalindrome(12345));
    }
}