package Recursividad;

public class SumaMatriz {
    public int sumaMatriz(int[][] matriz, int fila, int col) {
        if (fila == matriz.length) return 0;
        if (col == matriz[fila].length)
            return sumaMatriz(matriz, fila + 1, 0);
        return matriz[fila][col] + sumaMatriz(matriz, fila, col + 1);
    }
}
