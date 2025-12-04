import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cuantas edades va a ingresar: ");
        int n = sc.nextInt();

        int[] edades = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Edad " + (i + 1) + ": ");
            edades[i] = sc.nextInt();
        }

        int suma = 0;
        for (int i = 0; i < n; i++) {
            suma += edades[i];
        }
        double prom = (double) suma / n;

        int mayor = edades[0];
        int menor = edades[0];
        int mayoresEdad = 0;

        for (int i = 0; i < n; i++) {
            if (edades[i] > mayor) {
                mayor = edades[i];
            }
            if (edades[i] < menor) {
                menor = edades[i];
            }
            if (edades[i] >= 18) {
                mayoresEdad++;
            }
        }

        System.out.println("Promedio edades: " + prom);
        System.out.println("Edad mayor: " + mayor);
        System.out.println("Edad menor: " + menor);
        System.out.println("Mayores de edad: " + mayoresEdad);
    }
}