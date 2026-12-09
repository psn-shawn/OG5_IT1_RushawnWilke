package fibonacci_und_die_kaninchen;

public class Fibonacci {
    public static int fibonacci(int n) { // rechnet die erwachsi paare

        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {

        System.out.println("Fibonacci-Zahlen:");

        for (int n = 0; n <= 8; n++) {
            System.out.println("Monat " + n + ": "
                    + fibonacci(n) + " erwachsene Paare");
        }
    }

}