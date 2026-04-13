package Recursividad;

public class CopiarCadena {
    public String copiar(String original, int indice) {
        if (indice == original.length()) return "";
        return original.charAt(indice) + copiar(original, indice + 1);
    }
}
