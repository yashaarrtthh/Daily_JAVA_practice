// Write a Java method to compute the sum of the digits in an integer.


public class sumOfDigits {

    public static int SumOfDigits(int n) {

        int sum = 0;

        while (n > 0) {

            int lastDigit = n % 10;

            sum += lastDigit;

            n = n / 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        System.out.println(SumOfDigits(123));
    }
}


/*public class sumOfDigtis {

    public static int Sumofdigits (int n){

        int num = n%10;

        for (int i = 0; i < n; i++){

            n = n/10;

	        n%=10;

            num += n;

            }

        return num;

        }
public static void main(String[] agrs){

System.out.println(Sumofdigits(123));

    }
}*/


