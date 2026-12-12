
public class factorial {
    public static int Factorial(int n){
        int fact = 1;
        for (int i =0 ; i<=n; i++){
            fact = fact* i;
        }
        return fact;
    }
    public static void main(String[] args) {
        System.out.println(Factorial(5));
    }
    
}
