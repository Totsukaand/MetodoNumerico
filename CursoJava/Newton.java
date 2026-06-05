import java.util.Scanner;

public class Newton {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos puntos deseas ingresar?: ");
        int n = sc.nextInt();

        double[] x = new double[n];
        double[][] tabla = new double[n][n];

        // Captura de datos
        for (int i = 0; i < n; i++) {
            System.out.print("x[" + i + "] = ");
            x[i] = sc.nextDouble();

            System.out.print("f(x[" + i + "]) = ");
            tabla[i][0] = sc.nextDouble();
        }

        // Diferencias divididas
        for (int j = 1; j < n; j++) {
            for (int i = 0; i < n - j; i++) {
                tabla[i][j] = (tabla[i + 1][j - 1] - tabla[i][j - 1])
                        / (x[i + j] - x[i]);
            }
        }

        // Tabla de diferencias divididas
        System.out.println("\nTABLA DE DIFERENCIAS DIVIDIDAS");
        System.out.println("---------------------------------------");

        for (int i = 0; i < n; i++) {
            System.out.printf("%8.4f", x[i]);

            for (int j = 0; j < n - i; j++) {
                System.out.printf("%12.6f", tabla[i][j]);
            }
            System.out.println();
        }

        // Coeficientes de Newton
        System.out.println("\nCOEFICIENTES DE NEWTON");
        for (int i = 0; i < n; i++) {
            System.out.println("a" + i + " = " + tabla[0][i]);
        }

        // POLINOMIO SIMPLIFICADO
       
        double[] resultado = new double[n];
        double[] base = {1};

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < base.length; j++) {
                resultado[j] += tabla[0][i] * base[j];
            }

            if (i < n - 1) {

                double[] nuevaBase = new double[base.length + 1];

                for (int j = 0; j < base.length; j++) {
                    nuevaBase[j] += -x[i] * base[j];
                    nuevaBase[j + 1] += base[j];
                }

                base = nuevaBase;
            }
        }

        System.out.println("\nPOLINOMIO SIMPLIFICADO:");

        StringBuilder poli = new StringBuilder("P(x) = ");

        boolean primero = true;

        for (int i = n - 1; i >= 0; i--) {

            if (Math.abs(resultado[i]) < 1e-10)
                continue;

            double coef = resultado[i];

            if (!primero) {
                if (coef >= 0)
                    poli.append(" + ");
                else
                    poli.append(" - ");
            } else {
                if (coef < 0)
                    poli.append("-");
                primero = false;
            }

            coef = Math.abs(coef);

            if (i == 0) {
                poli.append(String.format("%.6f", coef));
            } else if (i == 1) {
                poli.append(String.format("%.6f", coef)).append("x");
            } else {
                poli.append(String.format("%.6f", coef))
                    .append("x^")
                    .append(i);
            }
        }

        System.out.println(poli);

       
        // TABLA DE GRAFICACIÓN
        
        System.out.print("\n¿Desde qué valor inicia la tabla?: ");
        double inicio = sc.nextDouble();

        System.out.print("¿Hasta qué valor termina la tabla?: ");
        double fin = sc.nextDouble();

        System.out.println("\nTABLA DE GRAFICACIÓN");
        System.out.println("----------------------");
        System.out.println("      x\t\tP(x)");

        for (double xv = inicio; xv <= fin; xv += 1) {

            double y = 0;

            for (int i = 0; i < n; i++) {
                y += resultado[i] * Math.pow(xv, i);
            }

            System.out.printf("%10.4f\t%10.4f%n", xv, y);
        }

        sc.close();
    }
}