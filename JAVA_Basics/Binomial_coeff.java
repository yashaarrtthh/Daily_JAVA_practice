public class Binomial_coeff {
    public static int Factorial(int n){
        int fact = 1;
        for(int i = 1; i <= n; i++){
            fact = fact * i;
        }
        return fact;
    }
    public static void bino_coeff(int n, int r){
        int fact_n = Factorial(n);
        int fact_r = Factorial(r);
        int fact_n_r = Factorial(n - r);
        int binomial_coefficient = fact_n / (fact_r * fact_n_r);
        System.out.println("Binomial Coefficient C(" + n + ", " + r + ") = " + binomial_coefficient);
    }
    public static void main(String[] args) {
       bino_coeff(5, 5);
    }
}