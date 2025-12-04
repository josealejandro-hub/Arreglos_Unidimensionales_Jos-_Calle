import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cuantos precios va a ingresar: ");
        int n = sc.nextInt();

        double[] precios = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Precio " + (i + 1) + ": ");
            precios[i] = sc.nextDouble();
        }

        double suma = 0;
        for (int i = 0; i < n; i++) {
            suma += precios[i];
        }
        double prom = suma / n;

        double mayor = precios[0];
        double menor = precios[0];

        for (int i = 1; i < n; i++) {
            if (precios[i] > mayor) {
                mayor = precios[i];
            }
            if (precios[i] < menor) {
                menor = precios[i];
            }
        }

        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + prom);
        System.out.println("Precio mayor: " + mayor);
        System.out.println("Precio menor: " + menor);
    }
}