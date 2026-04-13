package Recursividad;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner digite = new Scanner(System.in)) {
            int opcion = 0;

            do {
                System.out.println("Ingrese una opcion:"
                + "\n 1: Calcular factorial de un numero"
                + "\n 2: Numero invertido"
                + "\n 3: Sumatoria 1 + 1/2 + 1/3 + ... + 1/n"
                + "\n 4: Sumar los digitos de un numero"
                + "\n 5: Sumatoria hasta el numero leido"
                + "\n 6: Calcular la potencia (base^exponente)"
                + "\n 7: Maximo comun divisor (M.C.D.)"
                + "\n 8: Copiar una cadena en otra"
                + "\n 9: Cociente de la division entera (restas sucesivas)"
                + "\n 10: Multiplicacion mediante sumas sucesivas"
                + "\n 11: Suma de elementos de un vector"
                + "\n 12: Suma de elementos de una matriz"
                + "\n 13: Serie de Fibonacci"
                + "\n 14: Funcion de Ackerman (usar valores pequenos m<=3, n<=4)"
                + "\n 15: Salir");

                opcion = digite.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese un numero: ");
                        int numeroF = digite.nextInt();
                        Factorial f = new Factorial();
                        System.out.println("Factorial de " + numeroF + " = " + f.factorial(numeroF));
                        break;

                    case 2:
                        System.out.print("Ingrese un numero: ");
                        int Ninvertido = digite.nextInt();
                        NumeroInvertido invertido = new NumeroInvertido();
                        System.out.println("Invertido: " + invertido.invertir(Ninvertido, 0));
                        break;

                    case 3:
                        System.out.print("Ingrese un numero: ");
                        int n3 = digite.nextInt();
                        SumatoriaFracciones s = new SumatoriaFracciones();
                        System.out.printf("Sumatoria = %.4f%n", s.sumatoria(n3));
                        break;

                    case 4:
                        System.out.print("Ingrese un numero: ");
                        int D = digite.nextInt();
                        SumaDigitos sd = new SumaDigitos();
                        System.out.println("Suma de digitos: " + sd.sumaDigitos(D));
                        break;

                    case 5:
                        System.out.print("Ingrese un numero: ");
                        int S = digite.nextInt();
                        Sumatoria a = new Sumatoria();
                        System.out.println("Sumatoria = " + a.sumatoria(S));
                        break;

                    case 6:
                        System.out.print("Ingrese la base: ");
                        int base = digite.nextInt();
                        System.out.print("Ingrese el exponente: ");
                        int exp = digite.nextInt();
                        Potencia p = new Potencia();
                        System.out.println(base + "^" + exp + " = " + p.potencia(base, exp));
                        break;

                    case 7:
                        System.out.print("Ingrese M: ");
                        int m7 = digite.nextInt();
                        System.out.print("Ingrese N: ");
                        int z7 = digite.nextInt();
                        MCD mcd = new MCD();
                        System.out.println("MCD = " + mcd.mcd(m7, z7));
                        break;

                    case 8:
                        System.out.print("Ingrese una cadena: ");
                        String cadena = digite.next();
                        CopiarCadena cc = new CopiarCadena();
                        System.out.println("Cadena copiada: " + cc.copiar(cadena, 0));
                        break;

                    case 9:
                        System.out.print("Ingrese el dividendo: ");
                        int dividendo = digite.nextInt();
                        System.out.print("Ingrese el divisor: ");
                        int divisor = digite.nextInt();
                        Cociente c = new Cociente();
                        System.out.println("Cociente = " + c.cociente(dividendo, divisor));
                        break;

                    case 10:
                        System.out.print("Ingrese el primer numero: ");
                        int y = digite.nextInt();
                        System.out.print("Ingrese el segundo numero: ");
                        int b = digite.nextInt();
                        Multiplicacion l = new Multiplicacion();
                        System.out.println(y + " x " + b + " = " + l.multiplicarSuma(y, b));
                        break;

                    case 11:
                        System.out.print("Cuantos elementos tiene el vector: ");
                        int k = digite.nextInt();
                        int[] vector = new int[k];
                        for (int i = 0; i < k; i++) {
                            System.out.print("Elemento " + (i + 1) + ": ");
                            vector[i] = digite.nextInt();
                        }
                        SumaVector sv = new SumaVector();
                        System.out.println("Suma = " + sv.sumaVector(vector, 0));
                        break;

                    case 12:
                        System.out.print("Filas: ");
                        int filas = digite.nextInt();
                        System.out.print("Columnas: ");
                        int cols = digite.nextInt();
                        int[][] matriz = new int[filas][cols];
                        for (int i = 0; i < filas; i++)
                            for (int j = 0; j < cols; j++) {
                                System.out.print("Elemento [" + i + "][" + j + "]: ");
                                matriz[i][j] = digite.nextInt();
                            }
                        SumaMatriz sm = new SumaMatriz();
                        System.out.println("Suma = " + sm.sumaMatriz(matriz, 0, 0));
                        break;

                    case 13:
                        System.out.print("Ingrese el limite: ");
                        int limite = digite.nextInt();
                        System.out.print("Serie: ");
                        Fibonacci fib = new Fibonacci();
                        fib.fibonacci(0, 1, limite);
                        System.out.println();
                        break;

                    case 14:
                        System.out.print("Ingrese m (recomendado <= 3): ");
                        int m14 = digite.nextInt();
                        System.out.print("Ingrese n (recomendado <= 4): ");
                        int n14 = digite.nextInt();
                        Ackerman ack = new Ackerman();
                        System.out.println("Ackerman(" + m14 + "," + n14 + ") = " + ack.ackerman(m14, n14));
                        break;

                    case 15:
                        System.out.println("Saliendo...");
                        break;

                    default:
                        System.out.println("Opcion no valida, ingrese otro numero.");
                }
            } while (opcion != 15);
        }
    }
}
