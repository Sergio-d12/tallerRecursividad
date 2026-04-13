package Recursividad;

public class Cociente {
    public int cociente(int dividendo, int divisor) {
        if (dividendo < divisor) return 0;
        return 1 + cociente(dividendo - divisor, divisor);
    }
}
