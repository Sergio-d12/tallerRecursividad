package Recursividad;

public class MCD {
    public int mcd(int m, int z) {
        if (z == 0) return m;
        return mcd(z, m % z);
    }
}
