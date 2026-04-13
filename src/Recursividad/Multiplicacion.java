package Recursividad;

public class Multiplicacion {
    public int multiplicarSuma(int y, int b) {
        if (b == 0) return 0;
        return y + multiplicarSuma(y, b - 1);
    }
}
