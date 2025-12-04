import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cuantos estudiantes: ");
        int n = sc.nextInt();

        double[] notas = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nota estudiante " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        double suma = 0;
        for (int i = 0; i < n; i++) {
            suma += notas[i];
        }
        double prom = suma / n;

        double mayor = notas[0];
        double menor = notas[0];
        int aprobados = 0;

        for (int i = 0; i < n; i++) {
            if (notas[i] > mayor) {
                mayor = notas[i];
            }
            if (notas[i] < menor) {
                menor = notas[i];
            }
            if (notas[i] >= 7) {
                aprobados++;
            }
        }

        System.out.println("Promedio: " + prom);
        System.out.println("Nota mayor: " + mayor);
        System.out.println("Nota menor: " + menor);
        System.out.println("Cantidad de aprobados: " + aprobados);
    }
}