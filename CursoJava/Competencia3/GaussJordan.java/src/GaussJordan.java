import java.util.Scanner;

public class GaussJordan {

    static final double EPS = 1e-9;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de ecuacioness (n): ");
        int n = sc.nextInt();

        double[][] matriz = new double[n][n + 1];

        System.out.println("\nIngrese los coeficientes de la matriz aumentada:");

        for (int i = 0; i < n; i++) {
            System.out.println("\nEcuación " + (i + 1) + ":");
            for (int j = 0; j <= n; j++) {
                if (j == n) {
                    System.out.print("Término independiente: ");
                } else {
                    System.out.print("Coeficiente x" + (j + 1) + ": ");
                }
                matriz[i][j] = sc.nextDouble();
            }
        }

        resolver(matriz);
        sc.close();
    }

    public static void resolver(double[][] matriz) {
        int n = matriz.length;

        System.out.println("\n=========== GAUSS-JORDAN ===========\n");
        imprimir(matriz, "MATRIZ INICIAL");

        for (int k = 0; k < n; k++) {

            
            int filaMax = k;
            for (int i = k + 1; i < n; i++) {
                if (Math.abs(matriz[i][k]) > Math.abs(matriz[filaMax][k])) {
                    filaMax = i;
                }
            }

           
            if (Math.abs(matriz[filaMax][k]) < EPS) {
                continue;
            }

            if (filaMax != k) {
                double[] temp = matriz[k];
                matriz[k] = matriz[filaMax];
                matriz[filaMax] = temp;
            }

           
            double pivote = matriz[k][k];
            for (int j = 0; j <= n; j++) {
                matriz[k][j] /= pivote;

          
                if (Math.abs(matriz[k][j]) < EPS) {
                    matriz[k][j] = 0;
                }
            }

            
            matriz[k][k] = 1.0;

           
            for (int i = 0; i < n; i++) {

                if (i != k) {

                    double factor = matriz[i][k];

                    if (Math.abs(factor) > EPS) {

                        for (int j = 0; j <= n; j++) {
                            matriz[i][j] -= factor * matriz[k][j];

                           
                            if (Math.abs(matriz[i][j]) < EPS) {
                                matriz[i][j] = 0;
                            }
                        }
                    }
                }
            }

            imprimir(matriz, "Paso " + (k + 1));
        }

        analizarSistema(matriz);
    }

    public static void analizarSistema(double[][] matriz) {
        int n = matriz.length;

        boolean inconsistente = false;
        boolean infinitas = false;

        for (int i = 0; i < n; i++) {

            boolean todosCeros = true;

            for (int j = 0; j < n; j++) {
                if (Math.abs(matriz[i][j]) > EPS) {
                    todosCeros = false;
                    break;
                }
            }

            if (todosCeros && Math.abs(matriz[i][n]) > EPS) {
                inconsistente = true;
            }

            if (todosCeros && Math.abs(matriz[i][n]) < EPS) {
                infinitas = true;
            }
        }

        System.out.println("\n=========== RESULTADO FINAL ===========");
        imprimir(matriz, "MATRIZ REDUCIDA");

        if (inconsistente) {
            System.out.println("\nEl sistema NO tiene solución");
            return;
        }

        if (infinitas) {
            System.out.println("\nEl sistema tiene INFINITAS soluciones");
            return;
        }

        System.out.println("\nSOLUCIÓN ÚNICA:");
        for (int i = 0; i < n; i++) {
            System.out.printf("x%d = %.6f\n", (i + 1), matriz[i][n]);
        }
    }

    public static void imprimir(double[][] matriz, String titulo) {
        System.out.println("\n--- " + titulo + " ---");

        for (double[] fila : matriz) {
            for (double val : fila) {
                System.out.printf("%10.4f ", val);
            }
            System.out.println();
        }
    }
}