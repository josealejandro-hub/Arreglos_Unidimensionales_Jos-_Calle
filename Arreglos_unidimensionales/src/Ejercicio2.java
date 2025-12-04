import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] ventas = new double[31];

        System.out.print("Cuantos dias va a registrar (max 31): ");
        int dias = sc.nextInt();

        for (int i = 0; i < dias; i++) {
            System.out.print("Venta del dia " + (i + 1) + ": ");
            ventas[i] = sc.nextDouble();
        }

        double total = 0;
        for (int i = 0; i < dias; i++) {
            total += ventas[i];
        }

        double mayor = ventas[0];
        int diaMayor = 1;
        for (int i = 1; i < dias; i++) {
            if (ventas[i] > mayor) {
                mayor = ventas[i];
                diaMayor = i + 1;
            }
        }

        double sumaFines = 0;
        int contFines = 0;
        double sumaLaborales = 0;
        int contLaborales = 0;

        for (int i = 0; i < dias; i++) {
            int dia = i + 1;
            if (dia % 7 == 6 || dia % 7 == 0) {
                sumaFines += ventas[i];
                contFines++;
            } else {
                sumaLaborales += ventas[i];
                contLaborales++;
            }
        }

        double promFines = 0;
        if (contFines > 0) {
            promFines = sumaFines / contFines;
        }

        double promLaborales = 0;
        if (contLaborales > 0) {
            promLaborales = sumaLaborales / contLaborales;
        }

        System.out.println("Total ventas: " + total);
        System.out.println("Dia con mayor venta: " + diaMayor + " con " + mayor);
        System.out.println("Promedio fines de semana: " + promFines);
        System.out.println("Promedio dias laborales: " + promLaborales);
    }
}