// Exercício 21 – Somar dois arrays
import java.util.Scanner;

public class Array21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array1 = new int[5];
        int[] array2 = new int[5];
        int[] soma = new int[5];

        System.out.println("Valores do primeiro array:");
        for (int i = 0; i < array1.length; i++) {
            System.out.print("Posição " + i + ": ");
            array1[i] = scanner.nextInt();
        }

        System.out.println("Valores do segundo array:");
        for (int i = 0; i < array2.length; i++) {
            System.out.print("Posição " + i + ": ");
            array2[i] = scanner.nextInt();
        }

        // Soma posição por posição
        for (int i = 0; i < soma.length; i++) {
            soma[i] = array1[i] + array2[i];
        }

        System.out.println("\nArray soma:");
        for (int i = 0; i < soma.length; i++) {
            System.out.println(array1[i] + " + " + array2[i] + " = " + soma[i]);
        }

        scanner.close();
    }
}
