package Recursividad;

public class Fibonacci {
    public void fibonacci(int a, int b, int limite) {
        if (a > limite) return;
        System.out.print(a + " ");
        fibonacci(b, a + b, limite);
    }
}
