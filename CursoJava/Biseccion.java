import java.util.Scanner;

public class Biseccion {

    public static double f(double x) {
        return Math.exp(3 * x) - 4;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese la Funcion (default: e^(3x) - 4) :");

        System.out.print("Ingrese un valor para Xa: : ");
        double a = sc.nextDouble();

        System.out.print("Ingrese un valor para Xb: : ");
        double b = sc.nextDouble();

        System.out.print("Ingresa la tolerancia (ej. 0.01): : ");
        double tol = sc.nextDouble();

        System.out.printf("Intervalo (%.2f, %.2f) -> a: %.2f, b: %.2f\n", a, b, a, b);
        System.out.printf("Error < %.2f\n\n", tol);

        if (f(a) * f(b) >= 0) {
            System.out.println("No hay cambio de signo en el intervalo.");
            return;
        }

        int i = 0;
        double c, error;

        System.out.printf("%-3s %-10s %-10s %-12s %-12s %-12s %-10s\n",
                "i", "a", "b", "f(a)", "f(b)", "f(c)", "E");

        do {
            double aTemp = a;
            double bTemp = b;

            c = (a + b) / 2;
            i++;

            double fa = f(a);
            double fb = f(b);
            double fc = f(c);

            error = Math.abs(b - a) / 2;

            System.out.printf("%-3d %-10.6f %-10.6f %-12.6f %-12.6f %-12.6f %-10.6f\n",
                    i, aTemp, bTemp, fa, fb, fc, error);

            if (fa * fc < 0) {
                b = c;
            } else {
                a = c;
            }

        } while (error > tol);

        System.out.println("\nLa interseccion es: " + error);
    }
}