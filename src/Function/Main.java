package Function;

public class Main {

    public static int factorial (int n) {
        if (n == 1) return 1;
        int f = 1;
        for (int i = 1; i <= n; i++) {
            f *= i;
        }
        return f;
    }

    public static int binomialCoficent (int n, int k) {
       int nfactorial = factorial(n);
       int kfactorial = factorial(k);
       int nkr = factorial(n - k);

       return (nfactorial/(kfactorial*nkr));
    }
    public static void main(String[] args) {

        int n = 10;

        System.out.println(factorial(n));

        int a = 5;
        int b = 2;

        System.out.println(binomialCoficent (a, b));

    }
}
