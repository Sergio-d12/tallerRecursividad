package Recursividad;

public class SumatoriaFracciones {
    public double sumatoria(int n) {
        if (n == 0) return 0;
        return (1.0 / n) + sumatoria(n - 1);
    }
}
