package Recursividad;

public class Sumatoria {
    public int sumatoria(int n) {
        if (n == 0) return 0;
        return n + sumatoria(n - 1);
    }
}
