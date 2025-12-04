import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] horas = new int[12];
        int[] visitantes = new int[12];

        for (int i = 0; i < 12; i++) {
            System.out.print("Hora " + (i + 1) + ": ");
            horas[i] = sc.nextInt();
            System.out.print("Visitantes en esa hora: ");
            visitantes[i] = sc.nextInt();
        }

        int total = 0;
        for (int i = 0; i < 12; i++) {
            total += visitantes[i];
        }

        int mayor = visitantes[0];
        int horaMayor = horas[0];
        for (int i = 1; i < 12; i++) {
            if (visitantes[i] > mayor) {
                mayor = visitantes[i];
                horaMayor = horas[i];
            }
        }

        int menor = visitantes[0];
        int horaMenor = horas[0];
        for (int i = 1; i < 12; i++) {
            if (visitantes[i] < menor) {
                menor = visitantes[i];
                horaMenor = horas[i];
            }
        }

        System.out.println("Total visitantes: " + total);
        System.out.println("Hora con mas visitantes: " + horaMayor + " con " + mayor);
        System.out.println("Hora con menos visitantes: " + horaMenor + " con " + menor);
    }
}