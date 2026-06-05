import java.util.Scanner;

public class GaussSeidel {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Número de ecuaciones (n): ");
        int n = sc.nextInt();

        double[][] A = new double[n][n];
        double[] b = new double[n];
        double[] x = new double[n];
        double[] xAnterior = new double[n];

        System.out.println("\nIngrese los coeficientes:");

        for (int i = 0; i < n; i++) {
            System.out.println("\nEcuación " + (i + 1));
            for (int j = 0; j < n; j++) {
                System.out.print("Coeficiente de x" + (j + 1) + ": ");
                A[i][j] = sc.nextDouble();
            }
            System.out.print("Término independiente: ");
            b[i] = sc.nextDouble();
        }

        System.out.println("\nMatriz del sistema:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%8.2f ", A[i][j]);
            }
            System.out.printf("| %8.2f\n", b[i]);
        }

        System.out.println("\nValores iniciales:");
        for (int i = 0; i < n; i++) {
            System.out.print("x" + (i + 1) + ": ");
            x[i] = sc.nextDouble();
        }

        System.out.print("\nTolerancia: ");
        double tol = sc.nextDouble();

        System.out.print("Máximo de iteraciones: ");
        int maxIter = sc.nextInt();

        for (int i = 0; i < n; i++) {
            if (A[i][i] == 0) {
                System.out.println("\nError: división entre cero en ecuación " + (i + 1));
                return;
            }
        }

        if (!esDiagonalDominante(A)) {
            System.out.println("\nAdvertencia: no es diagonal dominante\n");
        }

        gaussSeidel(A, b, x, xAnterior, tol, maxIter);

        sc.close();
    }

    public static void gaussSeidel(double[][] A, double[] b, double[] x,
                                   double[] xAnterior, double tol, int maxIter) {

        int n = A.length;

        System.out.println("\n===== ITERACIONES =====");

        for (int k = 1; k <= maxIter; k++) {

            for (int i = 0; i < n; i++) {
                xAnterior[i] = x[i];
            }

            System.out.println("\nIteración " + k + ":");

            for (int i = 0; i < n; i++) {

                double suma = 0;
                String procedimiento = "";

                for (int j = 0; j < n; j++) {
                    if (j != i) {
                        suma += A[i][j] * x[j];
                        procedimiento += "(" + A[i][j] + "*" + x[j] + ") + ";
                    }
                }

                double nuevo = (b[i] - suma) / A[i][i];

                System.out.println(
                    "x" + (i + 1) + " = (" + b[i] + " - [" + procedimiento + "]) / "
                    + A[i][i] + " = " + nuevo
                );

                x[i] = nuevo;
            }

            double error = 0;
            for (int i = 0; i < n; i++) {
                double e = Math.abs(x[i] - xAnterior[i]);
                if (e > error) error = e;
            }

            System.out.println("Error = " + error);

            if (error < tol) {
                System.out.println("\nConvergencia alcanzada.");
                break;
            }
        }

        System.out.println("\nResultado final:");
        for (int i = 0; i < n; i++) {
            System.out.printf("x%d = %.6f\n", (i + 1), x[i]);
        }
    }

    public static boolean esDiagonalDominante(double[][] A) {

        int n = A.length;

        for (int i = 0; i < n; i++) {

            double suma = 0;

            for (int j = 0; j < n; j++) {
                if (j != i) {
                    suma += Math.abs(A[i][j]);
                }
            }

            if (Math.abs(A[i][i]) < suma) {
                return false;
            }
        }

        return true;
    }
}