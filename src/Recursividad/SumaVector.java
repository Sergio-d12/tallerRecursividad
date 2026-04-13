package Recursividad;

public class SumaVector {
    public int sumaVector(int[] vector, int indice) {
        if (indice == vector.length) return 0;
        return vector[indice] + sumaVector(vector, indice + 1);
    }
}
