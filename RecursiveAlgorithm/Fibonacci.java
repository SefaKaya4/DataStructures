package RecursiveAlgorithm;



public class Fibonacci {
    public static long fib(int n) {

        if ((n == 0) || (n == 1))
            return n;
        else
            return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {



        long sonuc = fib(10);

        System.out.println( sonuc);

    }
}
