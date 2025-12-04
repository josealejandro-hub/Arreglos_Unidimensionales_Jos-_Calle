import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cuantos numeros va a ingresar: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            nums[i] = sc.nextInt();
        }

        int suma = 0;
        int sumaPares = 0;
        int sumaImpares = 0;
        int contPares = 0;
        int contImpares = 0;

        for (int i = 0; i < n; i++) {
            suma += nums[i];
            if (nums[i] % 2 == 0) {
                sumaPares += nums[i];
                contPares++;
            } else {
                sumaImpares += nums[i];
                contImpares++;
            }
        }

        System.out.println("Suma total: " + suma);
        System.out.println("Suma numeros pares: " + sumaPares);
        System.out.println("Suma numeros impares: " + sumaImpares);
        System.out.println("Cantidad pares: " + contPares);
        System.out.println("Cantidad impares: " + contImpares);
    }
}