import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] temps = new double[7];

        for (int i = 0; i < 7; i++) {
            System.out.print("Temperatura dia " + (i + 1) + ": ");
            temps[i] = sc.nextDouble();
        }

        double suma = 0;
        for (int i = 0; i < 7; i++) {
            suma += temps[i];
        }
        double prom = suma / 7;

        double mayor = temps[0];
        double menor = temps[0];
        int diaMayor = 1;
        int diaMenor = 1;

        for (int i = 1; i < 7; i++) {
            if (temps[i] > mayor) {
                mayor = temps[i];
                diaMayor = i + 1;
            }
            if (temps[i] < menor) {
                menor = temps[i];
                diaMenor = i + 1;
            }
        }

        int cont = 0;
        for (int i = 0; i < 7; i++) {
            if (temps[i] > prom) {
                cont++;
            }
        }

        System.out.println("Promedio semanal: " + prom);
        System.out.println("Dia mas caliente: " + diaMayor + " con " + mayor);
        System.out.println("Dia mas frio: " + diaMenor + " con " + menor);
        System.out.println("Dias sobre el promedio: " + cont);
    }
}