package Recursividad;

public class NumeroInvertido {
    public int invertir(int n, int resultado) {
        if (n == 0) return resultado;
        resultado = resultado * 10 + (n % 10);
        return invertir(n / 10, resultado);
    }
}
